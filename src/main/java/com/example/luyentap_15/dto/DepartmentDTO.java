package com.example.luyentap_15.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentDTO {

    private Long id;

    @NotBlank(message = "Tên phòng ban không được để trống")
    private String name;

    @NotBlank(message = "Địa điểm không được để trống")
    private String location;
}

