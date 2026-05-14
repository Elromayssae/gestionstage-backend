package com.example.gestionstage.repository;

import com.example.gestionstage.entity.DemandeStage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DemandeStageRepository extends JpaRepository<DemandeStage, Long> {
    List<DemandeStage> findByStagiaireId(Long stagiaireId);

}