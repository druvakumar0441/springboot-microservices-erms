package com.erms.departmentservice.dto;

import java.time.LocalDateTime;

import com.erms.departmentservice.entity.DepartmentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentResponse {

    private Long id;
    private String departmentCode;
    private String departmentName;
    private String description;
    private DepartmentStatus status;

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
