package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Notification;
import com.example.gestionstage.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationRepository notificationRepository;

    @PostMapping
    public Notification ajouterNotification(@RequestBody Notification notification) {
        return notificationRepository.save(notification);
    }

    @GetMapping
    public List<Notification> afficherNotifications() {
        return notificationRepository.findAll();
    }

    @GetMapping("/{id}")
    public Notification getNotificationById(@PathVariable Long id) {
        return notificationRepository.findById(id).orElse(null);
    }

    @GetMapping("/stagiaire/{id}")
    public List<Notification> getNotificationsByStagiaire(@PathVariable Long id) {
        return notificationRepository.findByStagiaireId(id);
    }

    @PutMapping("/{id}")
    public Notification modifierNotification(@PathVariable Long id,
                                             @RequestBody Notification nouvelleNotification) {

        Notification notification = notificationRepository.findById(id).orElse(null);

        if (notification != null) {
            notification.setTitre(nouvelleNotification.getTitre());
            notification.setMessage(nouvelleNotification.getMessage());
            notification.setDateNotification(nouvelleNotification.getDateNotification());
            notification.setStatutLecture(nouvelleNotification.getStatutLecture());
            notification.setStagiaire(nouvelleNotification.getStagiaire());

            return notificationRepository.save(notification);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerNotification(@PathVariable Long id) {
        notificationRepository.deleteById(id);
        return "Notification supprimée avec succès";
    }
}