package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Convention;
import com.example.gestionstage.repository.ConventionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conventions")
@CrossOrigin("*")
public class ConventionController {

    @Autowired
    private ConventionRepository conventionRepository;

    @PostMapping
    public Convention ajouterConvention(@RequestBody Convention convention) {
        return conventionRepository.save(convention);
    }

    @GetMapping
    public List<Convention> afficherConventions() {
        return conventionRepository.findAll();
    }

    @GetMapping("/{id}")
    public Convention getConventionById(@PathVariable Long id) {
        return conventionRepository.findById(id).orElse(null);
    }

    @GetMapping("/stagiaire/{id}")
    public List<Convention> getConventionsByStagiaire(@PathVariable Long id) {
        return conventionRepository.findByStagiaireId(id);
    }

    @PutMapping("/{id}")
    public Convention modifierConvention(@PathVariable Long id,
                                         @RequestBody Convention nouvelleConvention) {

        Convention convention = conventionRepository.findById(id).orElse(null);

        if (convention != null) {
            convention.setTitre(nouvelleConvention.getTitre());
            convention.setDescription(nouvelleConvention.getDescription());
            convention.setDateCreation(nouvelleConvention.getDateCreation());
            convention.setStatut(nouvelleConvention.getStatut());
            convention.setStagiaire(nouvelleConvention.getStagiaire());

            return conventionRepository.save(convention);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerConvention(@PathVariable Long id) {
        conventionRepository.deleteById(id);
        return "Convention supprimée avec succès";
    }
}