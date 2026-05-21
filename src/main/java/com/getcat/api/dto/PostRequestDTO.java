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
    private String startDate;
    private String endDate;
    private Integer userId;
    private Integer serviceId;
    private Integer animalId;

}
