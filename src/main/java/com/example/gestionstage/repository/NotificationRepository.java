package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByStagiaireId(Long stagiaireId);

}