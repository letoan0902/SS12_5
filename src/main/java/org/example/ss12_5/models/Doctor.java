package org.example.ss12_5.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Doctor {
    private String doctorCode;
    private String fullName;
    private String specialty;
    private Integer yearsOfExperience;
    private String phoneNumber;
    private String address;
    private LocalDate startDate;
    private String avatarPath;
}
