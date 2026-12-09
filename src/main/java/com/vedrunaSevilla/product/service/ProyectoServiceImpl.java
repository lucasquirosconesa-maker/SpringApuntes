package com.vedrunaSevilla.product.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.vedrunaSevilla.product.persistance.model.Developer;
import com.vedrunaSevilla.product.persistance.model.Proyecto;
import com.vedrunaSevilla.product.persistance.repository.DeveloperRespository;
import com.vedrunaSevilla.product.persistance.repository.ProyectoRespository;
import com.vedrunaSevilla.product.persistance.repository.StatusRespository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor 
public class ProyectoServiceImpl implements ProyectoService {

    ProyectoRespository proyectoRespository;
    StatusRespository statusRespository;
    DeveloperRespository developerRespository;

    @Override
    public List<Proyecto> getAllProyectos() {
        return proyectoRespository.findAll();
    }

    @Override 
    public Proyecto getProyectoById(Long id) {
        Proyecto proyecto = proyectoRespository.findById(id).orElseThrow(() -> new RuntimeException("Proyecto not found with id: " + id));;
        return proyecto;
    }

    @Override 
    public List<Proyecto> getProyectoByName(String name) {
        List<Proyecto> proyectoList = new ArrayList<>();
        for (Proyecto proyecto : proyectoRespository.findAll()) {
            if (proyecto.getName().contains(name)) proyectoList.add(proyecto);
        }
        return proyectoList;
    }


    @Override
    public Proyecto createProyecto(Proyecto proyecto) {
        return proyectoRespository.save(proyecto);
    }

    @Override
    public Proyecto updateProyecto(Long id, Proyecto proyecto) {
        Proyecto existingProyecto = proyectoRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado con id: " + id));
        existingProyecto.setId(proyecto.getId());
        existingProyecto.setName(proyecto.getName());
        existingProyecto.setStarDate(proyecto.getStarDate());
        existingProyecto.setEndDate(proyecto.getEndDate());
        existingProyecto.setDescription(proyecto.getDescription());
        existingProyecto.setRepoUrl(proyecto.getRepoUrl());
        existingProyecto.setDemoUrl(proyecto.getDemoUrl());
        existingProyecto.setPicture(proyecto.getPicture());
        existingProyecto.setStatus(proyecto.getStatus());
        return proyectoRespository.save(existingProyecto);
    }

    @Override 
    public void deleteProyecto(Long id) {
        Proyecto existingProyecto = proyectoRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado con id: " + id));
        proyectoRespository.delete(existingProyecto);
    }

    @Override
    public List<Proyecto> getProyectosStatus(Long id) {
        statusRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Status no encontrado con id: " + id));
        List<Proyecto> proyectos = new ArrayList<>();
        for (Proyecto proyecto : proyectoRespository.findAll()) {
            if (proyecto.getStatus().getId() == id) {
                proyectos.add(proyecto);
            }
        }
        return proyectos;
    }

    @Override
    public void assignDeveloper(Long projectId, Long devId) {
        Proyecto proyecto = proyectoRespository.findById(projectId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado con id: " + projectId));
        Developer dev = developerRespository.findById(devId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado con id: " + devId));

        proyecto.getDeveloperList().add(dev);
        dev.getProyectoList().add(proyecto);

        proyectoRespository.save(proyecto);
        developerRespository.save(dev);
    }
}