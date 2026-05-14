package com.example.gestionstage.controller;

import com.example.gestionstage.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private StagiaireRepository stagiaireRepository;

    @Autowired
    private AdministrateurRepository administrateurRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private DemandeStageRepository demandeStageRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private ConventionRepository conventionRepository;

    @Autowired
    private RapportRepository rapportRepository;

    @Autowired
    private EntretienRepository entretienRepository;

    @Autowired
    private TacheRepository tacheRepository;

    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();

        stats.put("stagiaires", stagiaireRepository.count());
        stats.put("administrateurs", administrateurRepository.count());
        stats.put("services", serviceRepository.count());
        stats.put("demandes", demandeStageRepository.count());
        stats.put("notifications", notificationRepository.count());
        stats.put("conventions", conventionRepository.count());
        stats.put("rapports", rapportRepository.count());
        stats.put("entretiens", entretienRepository.count());
        stats.put("taches", tacheRepository.count());

        return stats;
    }
}