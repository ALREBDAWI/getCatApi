package com.getcat.api.dto;

import com.getcat.api.enums.AnimalSpecies;
import com.getcat.api.enums.ServiceType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostRequestDTO {
    private String description;
    private String animalPhoto;
    private LocalDate startDate;
    private LocalDate endDate;

    private ServiceType serviceType;

    private AnimalSpecies animalSpecies;

}
