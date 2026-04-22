package org.example.ss12_5.services;

import lombok.RequiredArgsConstructor;
import org.example.ss12_5.components.MedicalApplicationConfig;
import org.example.ss12_5.dtos.DoctorForm;
import org.example.ss12_5.models.Doctor;
import org.example.ss12_5.repositories.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final MedicalApplicationConfig applicationConfig;

    public List<Doctor> findDoctors(String phoneKeyword) {
        if (!StringUtils.hasText(phoneKeyword)) {
            return doctorRepository.findAll();
        }
        return doctorRepository.searchByPhoneNumber(phoneKeyword);
    }

    public DoctorForm getDoctorFormByCode(String doctorCode) {
        return mapToForm(findByDoctorCode(doctorCode));
    }

    public Doctor findByDoctorCode(String doctorCode) {
        return doctorRepository.findByDoctorCode(doctorCode)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay bac si co ma " + doctorCode));
    }

    public void addDoctor(DoctorForm doctorForm) {
        doctorRepository.save(mapToDoctor(doctorForm));
    }

    public void updateDoctor(String currentDoctorCode, DoctorForm doctorForm) {
        findByDoctorCode(currentDoctorCode);
        doctorRepository.update(currentDoctorCode, mapToDoctor(doctorForm));
    }

    public boolean isDoctorCodeDuplicated(String doctorCode, String currentDoctorCode) {
        return doctorRepository.existsByDoctorCode(doctorCode, currentDoctorCode);
    }

    public boolean isPhoneNumberDuplicated(String phoneNumber, String currentDoctorCode) {
        return doctorRepository.existsByPhoneNumber(phoneNumber, currentDoctorCode);
    }

    public List<String> getAvailableAvatarPaths() {
        String basePath = applicationConfig.getAvatarBasePath();
        return List.of(
                basePath + "/doctor-linh.svg",
                basePath + "/doctor-minh.svg",
                basePath + "/doctor-vinh.svg",
                basePath + "/doctor-chau.svg",
                basePath + "/doctor-lan.svg"
        );
    }

    private Doctor mapToDoctor(DoctorForm doctorForm) {
        return Doctor.builder()
                .doctorCode(doctorForm.getDoctorCode())
                .fullName(doctorForm.getFullName())
                .specialty(doctorForm.getSpecialty())
                .yearsOfExperience(doctorForm.getYearsOfExperience())
                .phoneNumber(doctorForm.getPhoneNumber())
                .address(doctorForm.getAddress())
                .startDate(doctorForm.getStartDate())
                .avatarPath(doctorForm.getAvatarPath())
                .build();
    }

    private DoctorForm mapToForm(Doctor doctor) {
        return DoctorForm.builder()
                .doctorCode(doctor.getDoctorCode())
                .fullName(doctor.getFullName())
                .specialty(doctor.getSpecialty())
                .yearsOfExperience(doctor.getYearsOfExperience())
                .phoneNumber(doctor.getPhoneNumber())
                .address(doctor.getAddress())
                .startDate(doctor.getStartDate())
                .avatarPath(doctor.getAvatarPath())
                .build();
    }
}
