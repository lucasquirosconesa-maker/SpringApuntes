package com.vedrunaSevilla.product.persistance.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "technologies")
@NoArgsConstructor
@Getter
@Setter
public class Technology {
    @Id
    @Column (name = "tech_id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column (name = "tech_name")
    private String name;

    @ManyToMany ( fetch = FetchType.LAZY)
    @JoinTable (name = "technologies_used_in_projects", joinColumns = {@JoinColumn(name = "technologies_tech_id", referencedColumnName = "tech_id")}
    , inverseJoinColumns = {@JoinColumn(name = "projects_project_id", referencedColumnName = "project_id")})
    private List<Proyecto> proyecto;
}
