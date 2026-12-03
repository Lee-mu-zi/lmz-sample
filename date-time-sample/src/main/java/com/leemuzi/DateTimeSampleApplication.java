package com.leemuzi;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DateTimeSampleApplication {
    public static void main(String[] args) {
        LocalDate localDate = LocalDate.of(2021, 1, 26);
        System.out.println(localDate);

        LocalDateTime localDateTime = LocalDateTime.of(2021, 1, 26, 12, 12, 22);
        System.out.println(localDateTime);

        LocalDate parse = LocalDate.parse("2021-01-26");
        System.out.println(parse);

    }
}