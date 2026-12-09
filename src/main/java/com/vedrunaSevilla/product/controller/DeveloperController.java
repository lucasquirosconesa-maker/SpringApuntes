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
import com.vedrunaSevilla.product.controller.dto.DeveloperDto;
import com.vedrunaSevilla.product.persistance.model.DevRank;
import com.vedrunaSevilla.product.persistance.model.Developer;
import com.vedrunaSevilla.product.service.DeveloperService;

@RestController
@RequestMapping ("/api/v1/developers")
@CrossOrigin
public class DeveloperController {

    DeveloperService developerService;
    Converter converter;

    DeveloperController(DeveloperService DeveloperService, Converter converter) {
        this.developerService = DeveloperService;
        this.converter = converter;
    }

    @GetMapping 
    public ResponseEntity<List<DeveloperDto>> getAllDevelopers() {
        return ResponseEntity.ok(developerService.getAllDevelopers().stream().map(converter::convertToDto).collect(Collectors.toList()));
    }

    @GetMapping ("/{id}")
    public ResponseEntity<DeveloperDto> getDeveloperById(@PathVariable Long id) {
        Developer Developer = developerService.getDeveloperById(id);

        return ResponseEntity.status(HttpStatus.OK).body(converter.convertToDto(Developer));
    }

    @PostMapping 
    public ResponseEntity<DeveloperDto> createDeveloper(@RequestBody DeveloperDto DeveloperDto) {
        Developer Developer = converter.convertToEntity(DeveloperDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.convertToDto(developerService.createDeveloper(Developer)));
    }
    @PutMapping ("/{id}")
    public ResponseEntity<DeveloperDto> updateDeveloper(@PathVariable Long id, @RequestBody DeveloperDto DeveloperDto) {
        Developer Developer = converter.convertToEntity(DeveloperDto);
        return ResponseEntity.ok(converter.convertToDto(developerService.updateDeveloper(id, Developer)));
    }
    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteDeveloper(@PathVariable Long id) {
        developerService.deleteDeveloper(id);
        return ResponseEntity.noContent().build();          
    }

    @GetMapping ("/ranking")
    public ResponseEntity<List<DevRank>> getRankings() {
        return ResponseEntity.ok(developerService.getDevRanking());
    }
}