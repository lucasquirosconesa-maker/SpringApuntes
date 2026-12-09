package com.vedrunaSevilla.product.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.vedrunaSevilla.product.persistance.model.Technology;
import com.vedrunaSevilla.product.persistance.repository.TechnologyRespository;

@Service
public class TechnologyServiceImpl implements TechnologyService {

    TechnologyRespository TechnologyRespository;

    public TechnologyServiceImpl(TechnologyRespository TechnologyRespository) {
        this.TechnologyRespository = TechnologyRespository;
    }

    @Override
    public List<Technology> getAllTechnologys() {
        return TechnologyRespository.findAll();
    }

    @Override 
    public Technology getTechnologyById(Long id) {
        return TechnologyRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tecnología no encontrado con id: " + id));
    }

    @Override
    public Technology createTechnology(Technology Technology) {
        return TechnologyRespository.save(Technology);
    }
    @Override 
    public Technology updateTechnology(Long id, Technology Technology) {
        Technology existingTechnology = TechnologyRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tecnología no encontrado con id: " + id));
        existingTechnology.setName(Technology.getName());
        return TechnologyRespository.save(existingTechnology);
    }
    @Override 
    public void deleteTechnology(Long id) {
        Technology existingTechnology = TechnologyRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tecnología no encontrado con id: " + id));
        TechnologyRespository.delete(existingTechnology);
    }
}
