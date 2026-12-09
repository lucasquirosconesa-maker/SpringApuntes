package com.vedrunaSevilla.product.service;

import java.util.List;

import com.vedrunaSevilla.product.persistance.model.Proyecto;

public interface ProyectoService {
    public List<Proyecto> getAllProyectos();
    public Proyecto getProyectoById(Long id);
    public List<Proyecto> getProyectoByName(String name);
    public Proyecto createProyecto(Proyecto Proyecto);
    public Proyecto updateProyecto(Long id, Proyecto proyecto);
    public void deleteProyecto(Long id);

    public List<Proyecto> getProyectosStatus(Long id);
    public void assignDeveloper(Long projectId, Long devId);
}