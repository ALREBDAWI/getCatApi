package com.getcat.api.repo;

import com.getcat.api.enums.AnimalSpecies;
import com.getcat.api.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnimalRepo extends JpaRepository<Animal, Integer> {
    Optional<Animal> findBySpecies(AnimalSpecies species);
}
