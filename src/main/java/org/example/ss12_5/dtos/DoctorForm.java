package org.example.ss12_5.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class DoctorForm {
    @NotBlank(message = "Ma bac si khong duoc de trong")
    @Pattern(regexp = "DOC-\\d{3}", message = "Ma bac si phai theo dinh dang DOC-001")
    private String doctorCode;

    @NotBlank(message = "Ten bac si khong duoc de trong")
    private String fullName;

    @NotBlank(message = "Chuyen khoa khong duoc de trong")
    private String specialty;

    @NotNull(message = "Nam kinh nghiem khong duoc de trong")
    @Min(value = 0, message = "Nam kinh nghiem phai lon hon hoac bang 0")
    private Integer yearsOfExperience;

    @NotBlank(message = "So dien thoai khong duoc de trong")
    @Pattern(regexp = "0\\d{9}", message = "So dien thoai phai gom 10 chu so va bat dau bang 0")
    private String phoneNumber;

    @NotBlank(message = "Dia chi khong duoc de trong")
    @Size(min = 8, message = "Dia chi can chi tiet hon")
    private String address;

    @NotNull(message = "Ngay vao lam khong duoc de trong")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @NotBlank(message = "Vui long chon avatar")
    private String avatarPath;
}
