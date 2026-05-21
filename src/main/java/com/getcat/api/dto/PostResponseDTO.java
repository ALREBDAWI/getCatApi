package com.getcat.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostResponseDTO {
    private Integer postId;

    private String description;

    private String animalPhoto;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalDateTime createdAt;

    private Boolean isDeleted;

    private UserBasicDTO user;

    private AnimalBasicDTO animal;

    private PetServiceBasicDTO petService;
}
