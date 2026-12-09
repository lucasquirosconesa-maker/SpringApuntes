package com.vedrunaSevilla.product.service;

import java.util.List;

import com.vedrunaSevilla.product.persistance.model.DevRank;
import com.vedrunaSevilla.product.persistance.model.Developer;

public interface DeveloperService {
    public List<Developer> getAllDevelopers();
    public Developer getDeveloperById(Long id);
    public Developer createDeveloper(Developer Developer);
    public Developer updateDeveloper(Long id, Developer Developer);
    public void deleteDeveloper(Long id);

    public List<DevRank> getDevRanking();
}
