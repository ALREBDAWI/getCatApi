package com.getcat.api.service;

import com.getcat.api.dto.PetServiceResponseDTO;
import com.getcat.api.model.PetService;
import com.getcat.api.repo.PetServiceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PetServiceService {

    private final PetServiceRepo petServiceRepo;

    public List<PetServiceResponseDTO> getAllServices(){
        return petServiceRepo.findAll()
                .stream()
                .map(this::mapToPetServiceResponseDTO)
                .toList();
    }

    private PetServiceResponseDTO mapToPetServiceResponseDTO(PetService petService){
        if(petService == null){
            return null;
        }
        return PetServiceResponseDTO.builder()
                .serviceId(petService.getServiceId())
                .serviceType(petService.getServiceType() == null ? null : petService.getServiceType().name())
                .build();
    }

    // we need to rethink of error handling
    public PetService getServiceById(Integer id){
        return petServiceRepo.findById(id).orElseThrow(()->new RuntimeException("Service not found with id: "+id));
    }

}
