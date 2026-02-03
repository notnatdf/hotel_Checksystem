package org.example.hotellist.service;

import lombok.RequiredArgsConstructor;
import org.example.hotellist.mapper.GuestMapper;
import org.example.hotellist.model.Guest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestMapper guestMapper;
    private final RoomPricingPolicy roomPricingPolicy;

    /**
     * 투숙 중/검색 결과 손님 목록 조회
     */
    public List<Guest> getGuests(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return guestMapper.searchGuestsByName(keyword.trim());
        }
        return guestMapper.getAllGuests();
    }

    /**
     * 퇴실 완료 손님 목록(히스토리) 조회
     */
    public List<Guest> getCheckedOutGuests() {
        return guestMapper.getCheckedOutGuests();
    }

    /**
     * 예상 매출 계산 (요금 정책 컴포넌트 사용)
     */
    public long calculateEstimatedRevenue(List<Guest> guests) {
        long estimatedRevenue = 0;
        for (Guest guest : guests) {
            estimatedRevenue += roomPricingPolicy.calculatePrice(guest.getRoomNumber());
        }
        return estimatedRevenue;
    }

    /**
     * 누적 완료 매출 계산
     */
    public long calculateTotalCompletedRevenue(List<Guest> checkedOutGuests) {
        long totalCompletedRevenue = 0;
        for (Guest guest : checkedOutGuests) {
            totalCompletedRevenue += roomPricingPolicy.calculatePrice(guest.getRoomNumber());
        }
        return totalCompletedRevenue;
    }

    /**
     * 모든 객실 번호 생성 (1~5층, 각 1~10호)
     */
    public List<String> generateAllRooms() {
        List<String> allRooms = new ArrayList<>();
        for (int floor = 1; floor <= 5; floor++) {
            for (int room = 1; room <= 10; room++) {
                allRooms.add(floor + (room < 10 ? "0" + room : String.valueOf(room)));
            }
        }
        return allRooms;
    }

    /**
     * 투숙 중 손님 기준 객실 → 손님 맵 구성
     */
    public Map<String, Guest> buildRoomGuestMap(List<Guest> stayingGuests) {
        Map<String, Guest> roomMap = new HashMap<>();
        for (Guest guest : stayingGuests) {
            if (guest.getRoomNumber() != null) {
                roomMap.put(guest.getRoomNumber(), guest);
            }
        }
        return roomMap;
    }

    public void registerGuest(Guest guest) {
        guestMapper.insertGuest(guest);
    }

    public void checkoutGuest(int id) {
        guestMapper.deleteGuest(id);
    }

    public Guest getGuestById(int id) {
        return guestMapper.getGuestById(id);
    }

    public void updateGuest(Guest guest) {
        guestMapper.updateGuest(guest);
    }

    public void updateCleaningStatus(String roomNumber, String status) {
        guestMapper.updateCleaningStatus(roomNumber, status);
    }
}


