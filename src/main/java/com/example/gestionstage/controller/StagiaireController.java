package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Stagiaire;
import com.example.gestionstage.repository.StagiaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stagiaires")
@CrossOrigin("*")
public class StagiaireController {

    @Autowired
    private StagiaireRepository stagiaireRepository;

    @PostMapping
    public Stagiaire ajouterStagiaire(@RequestBody Stagiaire stagiaire) {
        return stagiaireRepository.save(stagiaire);
    }

    @GetMapping
    public List<Stagiaire> afficherStagiaires() {
        return stagiaireRepository.findAll();
    }
    @DeleteMapping("/{id}")
    public String supprimerStagiaire(@PathVariable Long id) {
        stagiaireRepository.deleteById(id);
        return "Stagiaire supprimé avec succès";
    }
    @PutMapping("/{id}")
    public Stagiaire modifierStagiaire(@PathVariable Long id,
                                       @RequestBody Stagiaire nouveauStagiaire) {

        Stagiaire stagiaire = stagiaireRepository.findById(id).orElse(null);

        if (stagiaire != null) {
            stagiaire.setNom(nouveauStagiaire.getNom());
            stagiaire.setPrenom(nouveauStagiaire.getPrenom());
            stagiaire.setEmail(nouveauStagiaire.getEmail());
            stagiaire.setMotDePasse(nouveauStagiaire.getMotDePasse());
            stagiaire.setTelephone(nouveauStagiaire.getTelephone());
            stagiaire.setCin(nouveauStagiaire.getCin());
            stagiaire.setEtablissement(nouveauStagiaire.getEtablissement());
            stagiaire.setFiliere(nouveauStagiaire.getFiliere());
            stagiaire.setNiveau(nouveauStagiaire.getNiveau());
            stagiaire.setStatut(nouveauStagiaire.getStatut());

            return stagiaireRepository.save(stagiaire);
        }

        return null;
    }
    @PostMapping("/login")
    public Stagiaire login(@RequestParam String email,
                           @RequestParam String motDePasse) {

        return stagiaireRepository.findByEmailAndMotDePasse(email, motDePasse);
    }
}