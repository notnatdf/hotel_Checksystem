package org.example.hotellist.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 객실 요금 정책을 담당하는 컴포넌트.
 * 층수별 기본 요금을 application.properties로 설정할 수 있도록 분리했습니다.
 */
@Component
public class RoomPricingPolicy {

    @Value("${room.price.floor5:150000}")
    private long floor5Price;

    @Value("${room.price.floor3to4:80000}")
    private long floor3to4Price;

    @Value("${room.price.default:50000}")
    private long defaultPrice;

    public long calculatePrice(String roomNumber) {
        if (roomNumber == null || roomNumber.isBlank()) {
            return defaultPrice;
        }
        try {
            int floor = Integer.parseInt(roomNumber.substring(0, 1));
            if (floor == 5) {
                return floor5Price;
            } else if (floor >= 3) {
                return floor3to4Price;
            } else {
                return defaultPrice;
            }
        } catch (Exception e) {
            return defaultPrice;
        }
    }
}

