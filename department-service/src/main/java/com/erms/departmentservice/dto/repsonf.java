package com.erms.departmentservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class repsonf {

    private Long id;

    private String departmentCode;

    private String departmentName;

    private String description;

    private Boolean active;
}