package com.vedrunaSevilla.product.persistance.model;

import java.sql.Date;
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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "projects")
@NoArgsConstructor 
@Getter
@Setter
public class Proyecto {
    @Id 
    @Column (name = "project_id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column (name = "project_name")
    private String name;

    @Column (name = "start_date")
    private Date starDate;

    @Column (name = "end_date")
    private Date endDate;

    @Column(name = "description") 
    private String description;

    @Column (name = "repository_url")
    private String repoUrl;

    @Column (name = "demo_url")
    private String demoUrl;
    
    @Column(name = "picture") 
    private String picture;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id", referencedColumnName = "status_id")
    private Status status;

    @ManyToMany ( fetch = FetchType.LAZY)
    @JoinTable (name = "developers_worked_on_projects", joinColumns = {@JoinColumn(name = "projects_project_id", referencedColumnName = "project_id")}
    , inverseJoinColumns = {@JoinColumn(name = "developers_dev_id", referencedColumnName = "dev_id")})
    List<Developer> developerList;

    @ManyToMany ( fetch = FetchType.LAZY)
    @JoinTable (name = "technologies_used_in_projects", joinColumns = {@JoinColumn(name = "projects_project_id", referencedColumnName = "project_id")}
    , inverseJoinColumns = {@JoinColumn(name = "technologies_tech_id", referencedColumnName = "tech_id")})
    List<Technology> technologyList;
}
