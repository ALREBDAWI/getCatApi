package com.getcat.api.dto;

import com.getcat.api.enums.AnimalSpecies;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnimalBasicDTO {
    private Integer animalId;

    private AnimalSpecies species;
}
