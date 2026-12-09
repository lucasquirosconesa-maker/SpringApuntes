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
import com.vedrunaSevilla.product.controller.dto.TechnologyDto;
import com.vedrunaSevilla.product.persistance.model.Technology;
import com.vedrunaSevilla.product.service.TechnologyService;

@RestController
@RequestMapping ("/api/v1/technology")
@CrossOrigin
public class TechnologyController {

    TechnologyService TechnologyService;
    Converter converter;

    TechnologyController(TechnologyService TechnologyService, Converter converter) {
        this.TechnologyService = TechnologyService;
        this.converter = converter;
    }

    @GetMapping 
    public ResponseEntity<List<TechnologyDto>> getAllProyectos() {
        return ResponseEntity.ok(TechnologyService.getAllTechnologys().stream().map(converter::convertToDto).collect(Collectors.toList()));
    }

    @GetMapping ("/{id}")
    public ResponseEntity<TechnologyDto> getTechnologyById(@PathVariable Long id) {
        Technology Technology = TechnologyService.getTechnologyById(id);
        return ResponseEntity.status(HttpStatus.OK).body(converter.convertToDto(Technology));
    }

    @PostMapping
    public ResponseEntity<TechnologyDto> createTechnology(@RequestBody TechnologyDto TechnologyDto) {
        Technology Technology = converter.convertToEntity(TechnologyDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.convertToDto(TechnologyService.createTechnology(Technology)));
    }


    @PutMapping ("/{id}")
    public ResponseEntity<TechnologyDto> updateTechnology(@PathVariable Long id, @RequestBody TechnologyDto TechnologyDto) {
        Technology Technology = converter.convertToEntity(TechnologyDto);
        return ResponseEntity.ok(converter.convertToDto(TechnologyService.updateTechnology(id, Technology)));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteTechnology(@PathVariable Long id) {
        TechnologyService.deleteTechnology(id);
        return ResponseEntity.noContent().build();
    }
}