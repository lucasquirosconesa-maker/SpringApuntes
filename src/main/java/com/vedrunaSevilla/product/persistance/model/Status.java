package com.vedrunaSevilla.product.persistance.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "status")
@NoArgsConstructor
@Getter
@Setter
public class Status {
    @Id 
    @Column (name = "status_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (name = "status_name")
    private String name;

    @OneToMany (mappedBy = "status", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    List<Proyecto> proyectoList;
}
