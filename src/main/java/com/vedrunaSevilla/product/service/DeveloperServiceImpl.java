package com.vedrunaSevilla.product.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.vedrunaSevilla.product.persistance.model.DevRank;
import com.vedrunaSevilla.product.persistance.model.Developer;
import com.vedrunaSevilla.product.persistance.repository.DeveloperRespository;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    DeveloperRespository DeveloperRespository;

    public DeveloperServiceImpl(DeveloperRespository DeveloperRespository) {
        this.DeveloperRespository = DeveloperRespository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return DeveloperRespository.findAll();
    }

    @Override 
    public Developer getDeveloperById(Long id) {
        return DeveloperRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer no encontrado con id: " + id));
    }

    @Override
    public Developer createDeveloper(Developer Developer) {
        return DeveloperRespository.save(Developer);
    }
    @Override 
    public Developer updateDeveloper(Long id, Developer developer) {
        Developer existingDeveloper = DeveloperRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer no encontrado con id: " + id));
        existingDeveloper.setName(developer.getName());
        existingDeveloper.setSurname(developer.getSurname());
        existingDeveloper.setEmail(developer.getEmail());
        existingDeveloper.setLinkedinUrl(developer.getLinkedinUrl());
        existingDeveloper.setGithubUrl(developer.getGithubUrl());
        return DeveloperRespository.save(existingDeveloper);
    }
    @Override 
    public void deleteDeveloper(Long id) {
        Developer existingDeveloper = DeveloperRespository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer no encontrado con id: " + id));
        DeveloperRespository.delete(existingDeveloper);
    }

    @SuppressWarnings("null")
	@Override
    public List<DevRank> getDevRanking() {
        List<DevRank> devRanks = new ArrayList<>();
        for (Developer dev : DeveloperRespository.findAll()) {
            DevRank devRank = new DevRank(dev.getId(), dev.getName(), dev.getProyectoList().size());
            devRanks.add(devRank);
        }
        devRanks.sort(Comparator.comparing(DevRank::getProjectCount, Comparator.nullsLast(Comparator.reverseOrder())));
        return devRanks;
    }
}
