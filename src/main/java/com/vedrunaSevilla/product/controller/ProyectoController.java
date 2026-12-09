package com.vedrunaSevilla.product.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vedrunaSevilla.product.controller.converter.Converter;
import com.vedrunaSevilla.product.controller.dto.ProyectoDto;
import com.vedrunaSevilla.product.persistance.model.Proyecto;
import com.vedrunaSevilla.product.service.ProyectoService;

@RestController
@RequestMapping ("/api/v1/proyectos")
@CrossOrigin 
public class ProyectoController {

    ProyectoService ProyectoService;
    Converter converter;

    ProyectoController(ProyectoService ProyectoService, Converter converter) {
        this.ProyectoService = ProyectoService;
        this.converter = converter;
    }

    @GetMapping 
    public ResponseEntity<List<ProyectoDto>> getAllProyectos() {
        return ResponseEntity.ok(ProyectoService.getAllProyectos().stream().map(converter::convertToDto).collect(Collectors.toList()));
    }

    @GetMapping ("/{name}")
    public ResponseEntity<List<ProyectoDto>> getProyectoByName(@PathVariable String name) {
        return ResponseEntity.ok(ProyectoService.getProyectoByName(name).stream().map(converter::convertToDto).collect(Collectors.toList()));
    }

    @PostMapping 
    public ResponseEntity<ProyectoDto> createProyecto(@RequestBody ProyectoDto ProyectoDto) {
        Proyecto Proyecto = converter.convertToEntity(ProyectoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.convertToDto(ProyectoService.createProyecto(Proyecto)));
    }
    @PutMapping ("/{id}")
    public ResponseEntity<ProyectoDto> updateProyecto(@PathVariable Long id, @RequestBody ProyectoDto ProyectoDto) {
        Proyecto Proyecto = converter.convertToEntity(ProyectoDto);
        return ResponseEntity.ok(converter.convertToDto(ProyectoService.updateProyecto(id, Proyecto)));
    }
    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteProyecto(@PathVariable Long id) {
        ProyectoService.deleteProyecto(id);
        return ResponseEntity.noContent().build();          
    }

    @GetMapping ("/status/{statusId}")
    public ResponseEntity<List<ProyectoDto>> getProyectosStatus(@PathVariable Long id) {
        return ResponseEntity.ok(ProyectoService.getProyectosStatus(id).stream().map(converter::convertToDto).collect(Collectors.toList()));
    }

    @PostMapping ("/{projectId}/developers/{devId}")
    public ResponseEntity<Void> assignDeveloper(@PathVariable Long projectId, @PathVariable Long devId) {
        ProyectoService.assignDeveloper(projectId, devId);
        return ResponseEntity.noContent().build();  
    }
}
