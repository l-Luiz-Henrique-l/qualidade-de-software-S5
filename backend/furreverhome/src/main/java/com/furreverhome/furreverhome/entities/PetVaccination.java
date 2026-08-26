package com.furreverhome.furreverhome.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@SuppressWarnings("java:S1068")
@Data
@NoArgsConstructor
public class PetVaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long petVaccineID;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "petID", referencedColumnName = "petID", nullable = false)
    private Pet pet;

    private String vaccineName;

    private boolean vaccineGiven;

    private LocalDate date;
}