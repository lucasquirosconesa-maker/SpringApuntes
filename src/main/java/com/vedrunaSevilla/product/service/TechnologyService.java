package com.vedrunaSevilla.product.service;

import java.util.List;

import com.vedrunaSevilla.product.persistance.model.Technology;

public interface TechnologyService {
    public List<Technology> getAllTechnologys();
    public Technology getTechnologyById(Long id);
    public Technology createTechnology(Technology Technology);
    public Technology updateTechnology(Long id, Technology Technology);
    public void deleteTechnology(Long id);
}
