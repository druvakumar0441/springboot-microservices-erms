package com.erms.departmentservice.service;

import java.util.List;

import com.erms.departmentservice.dto.DepartmentRequest;
import com.erms.departmentservice.dto.DepartmentResponse;

public interface DepartmentService {

    DepartmentResponse createDepartment(DepartmentRequest request);

    DepartmentResponse getDepartmentById(Long id);

    DepartmentResponse getDepartmentByCode(String departmentCode);

    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse updateDepartment(Long id, DepartmentRequest request);

    void deleteDepartment(Long id);
}