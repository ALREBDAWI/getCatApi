package com.getcat.api.dto;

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
    private Integer serviceId;
    private Integer animalId;

}
