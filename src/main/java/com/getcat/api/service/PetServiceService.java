package com.getcat.api.service;

import com.getcat.api.model.PetService;
import com.getcat.api.repo.PetServiceRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class PetServiceService {
    @Autowired
    private PetServiceRepo petServiceRepo;

    public List<PetService> getAllServices(){
        return petServiceRepo.findAll();
    }

    // we need to rethink of error handling
    public PetService getServiceById(Integer id){
        return petServiceRepo.findById(id).orElseThrow(()->new RuntimeException("Service not found with id: "+id));
    }

}
