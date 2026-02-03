package org.example.hotellist;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.hotellist.mapper")
public class HotellistApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotellistApplication.class, args);
    }

}
