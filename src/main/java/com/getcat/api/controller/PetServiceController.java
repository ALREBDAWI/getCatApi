package com.getcat.api.controller;

import com.getcat.api.dto.PetServiceResponseDTO;
import com.getcat.api.model.PetService;
import com.getcat.api.service.PetServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class PetServiceController {
    private final PetServiceService petServiceService;

    @GetMapping
    public List<PetServiceResponseDTO> getAllServices(){
        return petServiceService.getAllServices();
    }
}
