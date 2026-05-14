package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Tache;
import com.example.gestionstage.repository.TacheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taches")
@CrossOrigin("*")
public class TacheController {

    @Autowired
    private TacheRepository tacheRepository;

    @PostMapping
    public Tache ajouterTache(@RequestBody Tache tache) {
        return tacheRepository.save(tache);
    }

    @GetMapping
    public List<Tache> afficherTaches() {
        return tacheRepository.findAll();
    }

    @GetMapping("/{id}")
    public Tache getTacheById(@PathVariable Long id) {
        return tacheRepository.findById(id).orElse(null);
    }

    @GetMapping("/stagiaire/{id}")
    public List<Tache> getTachesByStagiaire(@PathVariable Long id) {
        return tacheRepository.findByStagiaireId(id);
    }

    @PutMapping("/{id}")
    public Tache modifierTache(@PathVariable Long id,
                               @RequestBody Tache nouvelleTache) {

        Tache tache = tacheRepository.findById(id).orElse(null);

        if (tache != null) {
            tache.setTitre(nouvelleTache.getTitre());
            tache.setDescription(nouvelleTache.getDescription());
            tache.setDateDebut(nouvelleTache.getDateDebut());
            tache.setDateFin(nouvelleTache.getDateFin());
            tache.setStatut(nouvelleTache.getStatut());
            tache.setStagiaire(nouvelleTache.getStagiaire());
            tache.setAdministrateur(nouvelleTache.getAdministrateur());

            return tacheRepository.save(tache);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerTache(@PathVariable Long id) {
        tacheRepository.deleteById(id);
        return "Tâche supprimée avec succès";
    }
}