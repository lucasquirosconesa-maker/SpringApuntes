package com.vedrunaSevilla.product.controller.dto;

import java.sql.Date;
import java.util.List;

import lombok.Data;

@Data 
public class ProyectoDto {
    private Long id;
    private String name;
    private Date starDate;
    private Date endDate;
    private String description;
    private String repoUrl;
    private String demoUrl;
    private String picture;
    private StatusDto status;

    private List<Long> developerList;
    private List<Long> technologyList;
}
