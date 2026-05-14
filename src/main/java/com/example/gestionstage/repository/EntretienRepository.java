package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Entretien;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EntretienRepository extends JpaRepository<Entretien, Long> {

}