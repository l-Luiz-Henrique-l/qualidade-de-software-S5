package com.furreverhome.furreverhome.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate; // Usando a API java.time

@Data
@Entity
@SuppressWarnings("java:S1068")
@Table(name = "pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long petID;
    
    private String type;
    private String breed;
    private String colour;
    private String gender;
    
    private LocalDate birthdate; // Atualizado para LocalDate

    private Integer age;

    @Lob
    @Column(length = 100000)
    private String petImage;

    @Column(length = 1000)
    private String petMedicalHistory;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "shelterID", referencedColumnName = "id")
    private Shelter shelter;

    private boolean adopted;
}