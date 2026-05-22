package com.getcat.api.model;

import com.getcat.api.enums.AnimalSpecies;
import jakarta.persistence.*;
import lombok.*;

@Data // doing the work of getters and setters
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ref_animals")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "animal_id")
    private Integer animalId;

    @Enumerated(EnumType.STRING)
    @Column(name = "species", length = 50,unique = true, nullable = false)
    private AnimalSpecies species;
}
