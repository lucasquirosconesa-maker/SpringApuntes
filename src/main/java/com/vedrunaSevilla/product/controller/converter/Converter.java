package com.vedrunaSevilla.product.controller.converter;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.vedrunaSevilla.product.controller.dto.DeveloperDto;
import com.vedrunaSevilla.product.controller.dto.ProyectoDto;
import com.vedrunaSevilla.product.controller.dto.StatusDto;
import com.vedrunaSevilla.product.controller.dto.TechnologyDto;
import com.vedrunaSevilla.product.persistance.model.Developer;
import com.vedrunaSevilla.product.persistance.model.Proyecto;
import com.vedrunaSevilla.product.persistance.model.Status;
import com.vedrunaSevilla.product.persistance.model.Technology;
import com.vedrunaSevilla.product.persistance.repository.DeveloperRespository;
import com.vedrunaSevilla.product.service.ProyectoService;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class Converter {
    ProyectoService proyectoService;
    DeveloperRespository developerRespository;

    public ProyectoDto convertToDto(Proyecto proyecto) {
        if (proyecto == null) {
            return null;
        }

        ProyectoDto dto = new ProyectoDto();
        dto.setId(proyecto.getId());
        dto.setName(proyecto.getName());
        dto.setStarDate(proyecto.getStarDate());
        dto.setEndDate(proyecto.getEndDate());
        dto.setDescription(proyecto.getDescription());
        dto.setRepoUrl(proyecto.getRepoUrl());
        dto.setDemoUrl(proyecto.getDemoUrl());
        dto.setPicture(proyecto.getPicture());
        dto.setStatus(convertToDto(proyecto.getStatus()));

        List<Long> developerDtos = new ArrayList<>();
        if (proyecto.getDeveloperList() != null) {
            for (Developer developer : proyecto.getDeveloperList()) {
                developerDtos.add(developer.getId());
            }
        }
        dto.setDeveloperList(developerDtos);

        return dto;
    }

    public Proyecto convertToEntity(ProyectoDto dto) {
        if (dto == null) {
            return null;
        }

        Proyecto proyecto = new Proyecto();
        proyecto.setName(dto.getName());
        proyecto.setStarDate(dto.getStarDate());
        proyecto.setEndDate(dto.getEndDate());
        proyecto.setDescription(dto.getDescription());
        proyecto.setRepoUrl(dto.getRepoUrl());
        proyecto.setDemoUrl(dto.getDemoUrl());
        proyecto.setPicture(dto.getPicture());
        proyecto.setStatus(convertToEntity(dto.getStatus()));

        List<Developer> developers = new ArrayList<>();
        if (dto.getDeveloperList() != null) {
            for (Long developerId : dto.getDeveloperList()) {
                developers.add(developerRespository.getReferenceById(developerId));
            }
        }
        proyecto.setDeveloperList(developers);

        return proyecto;
    }

    public DeveloperDto convertToDto(Developer developer) {
        if (developer == null) {
            return null;
        }

        DeveloperDto dto = new DeveloperDto();
        dto.setId(developer.getId());
        dto.setName(developer.getName());
        dto.setSurname(developer.getSurname());
        dto.setEmail(developer.getEmail());
        dto.setLinkedinUrl(developer.getLinkedinUrl());
        dto.setGithubUrl(developer.getGithubUrl());

        List<Long> proyectoIds = new ArrayList<>();
        if (developer.getProyectoList() != null) {
            for (Proyecto proyecto : developer.getProyectoList()) {
                if (proyecto != null && proyecto.getId() != null) {
                    proyectoIds.add(proyecto.getId());
                }
            }
        }
        dto.setProyectoIdList(proyectoIds);

        return dto;
    }

    public Developer convertToEntity(DeveloperDto dto) {
        if (dto == null) {
            return null;
        }

        Developer developer = new Developer();
        developer.setName(dto.getName());
        developer.setSurname(dto.getSurname());
        developer.setEmail(dto.getEmail());
        developer.setLinkedinUrl(dto.getLinkedinUrl());
        developer.setGithubUrl(dto.getGithubUrl());

        List<Proyecto> proyectos = new ArrayList<>();
        if (dto.getProyectoIdList() != null) {
            for (Long proyectoId : dto.getProyectoIdList()) {
                Proyecto proyecto = proyectoService.getProyectoById(proyectoId);
                if (proyecto != null) {
                    proyectos.add(proyecto);
                }
            }
        }
        developer.setProyectoList(proyectos);

        return developer;
    }

    public StatusDto convertToDto(Status status) {
        if (status == null) {
            return null;
        }

        StatusDto dto = new StatusDto();
        dto.setId(status.getId());
        dto.setName(status.getName());
        return dto;
    }

    public Status convertToEntity(StatusDto dto) {
        if (dto == null) {
            return null;
        }

        Status status = new Status();
        status.setName(dto.getName());
        return status;
    }


    public TechnologyDto convertToDto(Technology technology) {
        if (technology == null) {
            return null;
        }

        TechnologyDto dto = new TechnologyDto();
        dto.setId(technology.getId());
        dto.setName(technology.getName());
        return dto;
    }

    public Technology convertToEntity(TechnologyDto dto) {
        if (dto == null) {
            return null;
        }

        Technology technology = new Technology();
        technology.setName(dto.getName());
        return technology;
    }
}