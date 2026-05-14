package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Tache;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TacheRepository extends JpaRepository<Tache, Long> {
    List<Tache> findByStagiaireId(Long stagiaireId);
}