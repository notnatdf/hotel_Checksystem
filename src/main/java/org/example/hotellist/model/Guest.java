package org.example.hotellist.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Guest {
    private int id;

    @NotBlank(message = "이름은 필수 입력 항목입니다.")
    private String name;

    @NotBlank(message = "연락처를 입력해주세요.")
    @Pattern(
            regexp = "^(01[0-9]-?[0-9]{3,4}-?[0-9]{4})$",
            message = "전화번호 형식이 올바르지 않습니다. 예) 010-1234-5678"
    )
    private String phone;

    @NotBlank(message = "객실 번호를 입력해주세요.")
    @Pattern(
            regexp = "^[1-5](0[1-9]|10)$",
            message = "객실 번호 형식이 올바르지 않습니다. 예) 101 ~ 510"
    )
    private String roomNumber;

    private LocalDateTime checkInDate = LocalDateTime.now();

    private String status;

    private String memo;

    /**
     * DB 의 기본값(CLEAN)과 맞추기 위해 대문자로 설정
     */
    private String cleaningStatus = "CLEAN";
}


