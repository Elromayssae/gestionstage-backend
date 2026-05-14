package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Entretien;
import com.example.gestionstage.repository.EntretienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entretiens")
@CrossOrigin("*")
public class EntretienController {

    @Autowired
    private EntretienRepository entretienRepository;

    @PostMapping
    public Entretien ajouterEntretien(@RequestBody Entretien entretien) {
        return entretienRepository.save(entretien);
    }

    @GetMapping
    public List<Entretien> afficherEntretiens() {
        return entretienRepository.findAll();
    }

    @GetMapping("/{id}")
    public Entretien getEntretienById(@PathVariable Long id) {
        return entretienRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Entretien modifierEntretien(@PathVariable Long id,
                                       @RequestBody Entretien nouvelEntretien) {

        Entretien entretien = entretienRepository.findById(id).orElse(null);

        if (entretien != null) {
            entretien.setDateEntretien(nouvelEntretien.getDateEntretien());
            entretien.setHeure(nouvelEntretien.getHeure());
            entretien.setLieu(nouvelEntretien.getLieu());
            entretien.setResultat(nouvelEntretien.getResultat());
            entretien.setRemarque(nouvelEntretien.getRemarque());
            entretien.setDemandeStage(nouvelEntretien.getDemandeStage());

            return entretienRepository.save(entretien);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerEntretien(@PathVariable Long id) {
        entretienRepository.deleteById(id);
        return "Entretien supprimé avec succès";
    }
}