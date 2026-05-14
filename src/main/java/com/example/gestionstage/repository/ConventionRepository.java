package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Convention;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ConventionRepository extends JpaRepository<Convention, Long> {
    List<Convention> findByStagiaireId(Long stagiaireId);
}