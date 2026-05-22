package com.getcat.api.repo;

import com.getcat.api.enums.ServiceType;
import com.getcat.api.model.PetService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PetServiceRepo extends JpaRepository<PetService, Integer> {
    Optional<PetService> findPetServiceByServiceType(ServiceType serviceType);
}

