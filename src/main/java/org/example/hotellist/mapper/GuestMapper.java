package org.example.hotellist.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.hotellist.model.Guest;

import java.util.List;

@Mapper
public interface GuestMapper {

    List<Guest> getAllGuests();

    void insertGuest(Guest guest);

    /**
     * 실제로는 "삭제"가 아니라 상태를 CHECKED_OUT 으로 변경하는 메서드이므로
     * 도메인 관점에서는 checkout 으로 이해할 수 있음.
     */
    void deleteGuest(int id);

    Guest getGuestById(int id);

    void updateGuest(Guest guest);

    List<Guest> searchGuestsByName(String keyword);

    List<Guest> getCheckedOutGuests();

    void updateCleaningStatus(String roomNumber, String status);
}

