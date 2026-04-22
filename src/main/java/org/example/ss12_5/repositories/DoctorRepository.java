package org.example.ss12_5.repositories;

import org.example.ss12_5.models.Doctor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Repository
public class DoctorRepository {
    private final List<Doctor> doctors = new ArrayList<>(
            Arrays.asList(
                    Doctor.builder()
                            .doctorCode("DOC-001")
                            .fullName("Nguyen Hoang Anh")
                            .specialty("Tim mach")
                            .yearsOfExperience(12)
                            .phoneNumber("0901234567")
                            .address("12 Nguyen Trai, Ha Noi")
                            .startDate(LocalDate.of(2016, 3, 10))
                            .avatarPath("/images/doctors/doctor-linh.svg")
                            .build(),
                    Doctor.builder()
                            .doctorCode("DOC-002")
                            .fullName("Tran Thu Ha")
                            .specialty("Nhi khoa")
                            .yearsOfExperience(8)
                            .phoneNumber("0912345678")
                            .address("28 Le Loi, Da Nang")
                            .startDate(LocalDate.of(2019, 7, 18))
                            .avatarPath("/images/doctors/doctor-minh.svg")
                            .build(),
                    Doctor.builder()
                            .doctorCode("DOC-003")
                            .fullName("Pham Quang Vinh")
                            .specialty("Chan doan hinh anh")
                            .yearsOfExperience(15)
                            .phoneNumber("0987654321")
                            .address("75 Hai Ba Trung, Hue")
                            .startDate(LocalDate.of(2013, 11, 2))
                            .avatarPath("/images/doctors/doctor-vinh.svg")
                            .build(),
                    Doctor.builder()
                            .doctorCode("DOC-004")
                            .fullName("Le Bao Chau")
                            .specialty("Than kinh")
                            .yearsOfExperience(10)
                            .phoneNumber("0934567890")
                            .address("101 Cach Mang Thang 8, TP HCM")
                            .startDate(LocalDate.of(2017, 1, 15))
                            .avatarPath("/images/doctors/doctor-chau.svg")
                            .build()
            )
    );

    public List<Doctor> findAll() {
        return doctors.stream()
                .sorted(Comparator.comparing(Doctor::getDoctorCode))
                .toList();
    }

    public Optional<Doctor> findByDoctorCode(String doctorCode) {
        return doctors.stream()
                .filter(doctor -> doctor.getDoctorCode().equalsIgnoreCase(doctorCode))
                .findFirst();
    }

    public List<Doctor> searchByPhoneNumber(String phoneKeyword) {
        String normalizedKeyword = normalizePhone(phoneKeyword);
        return doctors.stream()
                .filter(doctor -> normalizePhone(doctor.getPhoneNumber()).contains(normalizedKeyword))
                .sorted(Comparator.comparing(Doctor::getDoctorCode))
                .toList();
    }

    public boolean existsByDoctorCode(String doctorCode, String excludedDoctorCode) {
        return doctors.stream()
                .anyMatch(doctor ->
                        doctor.getDoctorCode().equalsIgnoreCase(doctorCode)
                                && isDifferentDoctor(doctor, excludedDoctorCode));
    }

    public boolean existsByPhoneNumber(String phoneNumber, String excludedDoctorCode) {
        String normalizedPhone = normalizePhone(phoneNumber);
        return doctors.stream()
                .anyMatch(doctor ->
                        normalizePhone(doctor.getPhoneNumber()).equals(normalizedPhone)
                                && isDifferentDoctor(doctor, excludedDoctorCode));
    }

    public void save(Doctor doctor) {
        doctors.add(doctor);
    }

    public void update(String currentDoctorCode, Doctor updatedDoctor) {
        for (int index = 0; index < doctors.size(); index++) {
            Doctor currentDoctor = doctors.get(index);
            if (currentDoctor.getDoctorCode().equalsIgnoreCase(currentDoctorCode)) {
                doctors.set(index, updatedDoctor);
                return;
            }
        }
        throw new NoSuchElementException("Khong tim thay bac si co ma " + currentDoctorCode);
    }

    private boolean isDifferentDoctor(Doctor doctor, String excludedDoctorCode) {
        return excludedDoctorCode == null
                || !doctor.getDoctorCode().equalsIgnoreCase(excludedDoctorCode);
    }

    private String normalizePhone(String value) {
        return value == null ? "" : value.replaceAll("\\s+", "");
    }
}
