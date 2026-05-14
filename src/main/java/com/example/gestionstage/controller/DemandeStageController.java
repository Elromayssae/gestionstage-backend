package com.example.gestionstage.controller;

import com.example.gestionstage.entity.DemandeStage;
import com.example.gestionstage.repository.DemandeStageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demandes")
@CrossOrigin("*")
public class DemandeStageController {

    @Autowired
    private DemandeStageRepository demandeStageRepository;

    @PostMapping
    public DemandeStage ajouterDemande(@RequestBody DemandeStage demandeStage) {
        return demandeStageRepository.save(demandeStage);
    }

    @GetMapping
    public List<DemandeStage> afficherDemandes() {
        return demandeStageRepository.findAll();
    }

    @GetMapping("/{id}")
    public DemandeStage getDemandeById(@PathVariable Long id) {
        return demandeStageRepository.findById(id).orElse(null);
    }

    @GetMapping("/stagiaire/{id}")
    public List<DemandeStage> getDemandesByStagiaire(@PathVariable Long id) {
        return demandeStageRepository.findByStagiaireId(id);
    }

    @PutMapping("/{id}")
    public DemandeStage modifierDemande(@PathVariable Long id,
                                        @RequestBody DemandeStage nouvelleDemande) {

        DemandeStage demande = demandeStageRepository.findById(id).orElse(null);

        if (demande != null) {
            demande.setReference(nouvelleDemande.getReference());
            demande.setSujet(nouvelleDemande.getSujet());
            demande.setDateDebut(nouvelleDemande.getDateDebut());
            demande.setDateFin(nouvelleDemande.getDateFin());
            demande.setDateDemande(nouvelleDemande.getDateDemande());
            demande.setTypeStage(nouvelleDemande.getTypeStage());
            demande.setStatut(nouvelleDemande.getStatut());
            demande.setStagiaire(nouvelleDemande.getStagiaire());
            demande.setService(nouvelleDemande.getService());

            return demandeStageRepository.save(demande);
        }

        return null;
    }

    @PutMapping("/{id}/statut")
    public DemandeStage modifierStatut(@PathVariable Long id,
                                       @RequestParam String statut) {

        DemandeStage demande = demandeStageRepository.findById(id).orElse(null);

        if (demande != null) {
            demande.setStatut(statut);
            return demandeStageRepository.save(demande);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerDemande(@PathVariable Long id) {
        demandeStageRepository.deleteById(id);
        return "Demande supprimée avec succès";
    }
}