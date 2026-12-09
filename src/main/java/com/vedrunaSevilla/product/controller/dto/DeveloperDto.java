package com.vedrunaSevilla.product.controller.dto;

import java.util.List;

import lombok.Data;

@Data
public class DeveloperDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String linkedinUrl;
    private String githubUrl;

    List<Long> proyectoIdList;
}
