package com.example.luyentap_15.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Tên nhân viên không được để trống")
    private String name;

    @Email(message = "Email không hợp lệ")
    @NotBlank(message = "Email không được để trống")
    private String email;

    @NotBlank(message = "Trạng thái không được để trống")
    private String status;

    @NotNull(message = "Phòng ban không được để trống")
    private Long departmentId;

    private LocalDate hireDate;

    @NotNull(message = "Vui lòng chọn ảnh đại diện")
    private MultipartFile avatar;

    private String avatarFileName;
}
