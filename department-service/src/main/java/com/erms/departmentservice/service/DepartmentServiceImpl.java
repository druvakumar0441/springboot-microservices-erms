package com.erms.departmentservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erms.departmentservice.constants.CacheConstants;
import com.erms.departmentservice.constants.MessageConstants;
import com.erms.departmentservice.dto.DepartmentRequest;
import com.erms.departmentservice.dto.DepartmentResponse;
import com.erms.departmentservice.entity.Department;
import com.erms.departmentservice.exception.DuplicateResourceException;
import com.erms.departmentservice.exception.ResourceNotFoundException;
import com.erms.departmentservice.mapper.DepartmentMapper;
import com.erms.departmentservice.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {

    	log.info("Creating department with code : {}", request.getDepartmentCode());

        if (repository.existsByDepartmentCode(request.getDepartmentCode())) {
            throw new DuplicateResourceException(
            		MessageConstants.CODE_EXISTS);
        }

        Department department = mapper.toEntity(request);

        Department savedDepartment = repository.save(department);

        log.info("Department created successfully. Id : {}", savedDepartment.getId());

        return mapper.toResponse(savedDepartment);
    }

    @Override
    @Transactional(readOnly = true)
	/*
	 * @Cacheable( value = CacheConstants.DEPARTMENT_CACHE, key = "#id")
	 */
    public DepartmentResponse getDepartmentById(Long id) {

        log.info("Fetching Department : {}", id);

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                        		MessageConstants.NOT_FOUND + " Id : " + id));

        return mapper.toResponse(department);
    }

    @Override
    @Transactional(readOnly = true)
	/*
	 * @Cacheable( value = CacheConstants.DEPARTMENT_BY_CODE_CACHE, key =
	 * "#departmentCode")
	 */
    public DepartmentResponse getDepartmentByCode(String departmentCode) {

        Department department = repository.findByDepartmentCode(departmentCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with code : " + departmentCode));

        return mapper.toResponse(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {

        log.info("Fetching all departments");

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
	/*
	 * @CachePut( value = CacheConstants.DEPARTMENT_CACHE, key = "#id")
	 */
    public DepartmentResponse updateDepartment(Long id,
                                               DepartmentRequest request) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with id : " + id));

        if (!department.getDepartmentCode().equals(request.getDepartmentCode())
                && repository.existsByDepartmentCode(request.getDepartmentCode())) {

            throw new DuplicateResourceException(
                    "Department Code already exists.");
        }

        mapper.updateEntity(department, request);

        Department updatedDepartment = repository.save(department);

        log.info("Department Updated Successfully : {}", id);

        return mapper.toResponse(updatedDepartment);
    }

    @Override
	/*
	 * @CacheEvict( value = CacheConstants.DEPARTMENT_CACHE, key = "#id")
	 */
    public void deleteDepartment(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with id : " + id));

        repository.delete(department);

        log.info("Department Deleted Successfully : {}", id);
    }
}