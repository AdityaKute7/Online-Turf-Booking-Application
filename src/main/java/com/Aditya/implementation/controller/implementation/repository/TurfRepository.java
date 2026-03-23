package com.Aditya.implementation.controller.implementation.repository;

import com.Aditya.implementation.controller.implementation.model.Turf;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TurfRepository extends JpaRepository<Turf, Long> {
    List<Turf> findByOwnerUsername(String ownerUsername);
    List<Turf> findBySport(String sport);
}
