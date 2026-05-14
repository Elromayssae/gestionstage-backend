package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Rapport;
import com.example.gestionstage.repository.RapportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rapports")
@CrossOrigin("*")
public class RapportController {

    @Autowired
    private RapportRepository rapportRepository;

    @PostMapping
    public Rapport ajouterRapport(@RequestBody Rapport rapport) {
        return rapportRepository.save(rapport);
    }

    @GetMapping
    public List<Rapport> afficherRapports() {
        return rapportRepository.findAll();
    }

    @GetMapping("/{id}")
    public Rapport getRapportById(@PathVariable Long id) {
        return rapportRepository.findById(id).orElse(null);
    }

    @GetMapping("/stagiaire/{id}")
    public List<Rapport> getRapportsByStagiaire(@PathVariable Long id) {
        return rapportRepository.findByStagiaireId(id);
    }

    @PutMapping("/{id}")
    public Rapport modifierRapport(@PathVariable Long id,
                                   @RequestBody Rapport nouveauRapport) {

        Rapport rapport = rapportRepository.findById(id).orElse(null);

        if (rapport != null) {
            rapport.setTitre(nouveauRapport.getTitre());
            rapport.setDescription(nouveauRapport.getDescription());
            rapport.setFichier(nouveauRapport.getFichier());
            rapport.setDateDepot(nouveauRapport.getDateDepot());
            rapport.setStatut(nouveauRapport.getStatut());
            rapport.setStagiaire(nouveauRapport.getStagiaire());

            return rapportRepository.save(rapport);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerRapport(@PathVariable Long id) {
        rapportRepository.deleteById(id);
        return "Rapport supprimé avec succès";
    }
}