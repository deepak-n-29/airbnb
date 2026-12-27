package com.deepak.airbnb.dto;

import com.deepak.airbnb.entity.User;
import com.deepak.airbnb.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class GuestDto {
    private Long id;
    private String name;
    private Gender gender;
    private LocalDate dateOfBirth;
}
