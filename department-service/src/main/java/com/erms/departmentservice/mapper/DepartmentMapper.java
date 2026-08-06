package com.erms.departmentservice.mapper;

import org.springframework.stereotype.Component;

import com.erms.departmentservice.dto.DepartmentRequest;
import com.erms.departmentservice.dto.DepartmentResponse;
import com.erms.departmentservice.entity.Department;
import com.erms.departmentservice.entity.DepartmentStatus;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentRequest request) {

        if (request == null) {
            return null;
        }

        return Department.builder()
                .departmentCode(request.getDepartmentCode())
                .departmentName(request.getDepartmentName())
                .description(request.getDescription())
                .status(DepartmentStatus.ACTIVE)
                .build();
    }

    public DepartmentResponse toResponse(Department department) {

        return DepartmentResponse.builder()
                .id(department.getId())
                .departmentCode(department.getDepartmentCode())
                .departmentName(department.getDepartmentName())
                .description(department.getDescription())
                .status(department.getStatus())
                .createdDate(department.getCreatedDate())
                .updatedDate(department.getUpdatedDate())
                .build();
    }

    public void updateEntity(Department department,
                             DepartmentRequest request) {

        department.setDepartmentCode(request.getDepartmentCode());
        department.setDepartmentName(request.getDepartmentName());
        department.setDescription(request.getDescription());
        
    }

}