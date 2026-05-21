package com.getcat.api.repo;

import com.getcat.api.model.PetService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetServiceRepo extends JpaRepository<PetService, Integer> {
}
