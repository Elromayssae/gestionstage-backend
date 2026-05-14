package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ServiceRepository extends JpaRepository<Service, Long> {

}