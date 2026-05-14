package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Stagiaire;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StagiaireRepository extends JpaRepository<Stagiaire, Long> {
    Stagiaire findByEmailAndMotDePasse(String email, String motDePasse);

}