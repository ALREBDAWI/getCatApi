package com.getcat.api.dto;

import com.getcat.api.enums.ServiceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PetServiceBasicDTO {
    private Integer serviceId;

    private ServiceType serviceType;
}
