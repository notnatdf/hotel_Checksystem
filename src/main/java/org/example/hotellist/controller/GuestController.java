package org.example.hotellist.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hotellist.model.Guest;
import org.example.hotellist.service.GuestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class GuestController {

    private final GuestService guestService;

    @GetMapping("/guests")
    public String listGuests(@RequestParam(value = "keyword", required = false) String keyword,
                             HttpSession session,
                             Model model) {
        if (session.getAttribute("loginManager") == null) {
            return "redirect:/login";
        }

        List<Guest> guests = guestService.getGuests(keyword);
        List<Guest> history = guestService.getCheckedOutGuests();

        long estimatedRevenue = guestService.calculateEstimatedRevenue(guests);
        long totalCompletedRevenue = guestService.calculateTotalCompletedRevenue(history);

        model.addAttribute("guests", guests);
        model.addAttribute("history", history);
        model.addAttribute("estimated", estimatedRevenue);
        model.addAttribute("totalCompletedRevenue", totalCompletedRevenue);
        model.addAttribute("keyword", keyword);
        return "guestList";
    }

    @GetMapping("/guests/new")
    public String showRegisterForm(Model model) {
        model.addAttribute("guest", new Guest());
        return "guestRegister";
    }

    @PostMapping("/guests/new")
    public String registerGuest(@Valid Guest guest, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("errorMessage", "입력값을 다시 확인해주세요.");
            return "guestRegister";
        }

        guestService.registerGuest(guest);
        return "redirect:/guests";
    }

    @GetMapping("/guests/delete/{id}")
    public String deleteGuest(@PathVariable("id") int id) {
        guestService.checkoutGuest(id);
        return "redirect:/guests";
    }

    @GetMapping("/guests/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Guest guest = guestService.getGuestById(id);
        model.addAttribute("guest", guest);
        return "guestEdit";
    }

    @PostMapping("/guests/update")
    public String updateGuest(@Valid Guest guest, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("guest", guest);
            return "guestEdit";
        }
        guestService.updateGuest(guest);
        return "redirect:/guests";
    }

    @GetMapping("/guests/history")
    public String showHistory(Model model) {
        List<Guest> history = guestService.getCheckedOutGuests();
        model.addAttribute("history", history);
        return "guestHistory";
    }

    @GetMapping("/guests/rooms")
    public String showRoomStatus(Model model) {
        List<Guest> stayingGuests = guestService.getGuests(null);

        List<String> allRooms = guestService.generateAllRooms();
        Map<String, Guest> roomMap = guestService.buildRoomGuestMap(stayingGuests);

        model.addAttribute("allRooms", allRooms);
        model.addAttribute("roomMap", roomMap);
        return "roomStatus";
    }

    @GetMapping("/guests/rooms/clean")
    public String cleanRoom(@RequestParam("roomNumber") String roomNumber) {
        guestService.updateCleaningStatus(roomNumber, "CLEAN");
        return "redirect:/guests/rooms";
    }

    @GetMapping("/guests/rooms/requestClean")
    public String requestClean(@RequestParam("roomNumber") String roomNumber) {
        guestService.updateCleaningStatus(roomNumber, "DIRTY");
        return "redirect:/guests/rooms";
    }
}

