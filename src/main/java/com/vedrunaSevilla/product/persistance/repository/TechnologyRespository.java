package com.vedrunaSevilla.product.persistance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vedrunaSevilla.product.persistance.model.Technology;

public interface TechnologyRespository extends JpaRepository<Technology, Long> {

}