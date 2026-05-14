package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Administrateur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AdministrateurRepository extends JpaRepository<Administrateur, Long> {

    Administrateur findByEmailAndMotDePasse(String email, String motDePasse);

}