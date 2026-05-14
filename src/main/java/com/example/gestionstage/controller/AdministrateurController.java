package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Administrateur;
import com.example.gestionstage.repository.AdministrateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin("*")
public class AdministrateurController {

    @Autowired
    private AdministrateurRepository administrateurRepository;

    @PostMapping
    public Administrateur ajouterAdmin(@RequestBody Administrateur admin) {
        return administrateurRepository.save(admin);
    }

    @GetMapping
    public List<Administrateur> afficherAdmins() {
        return administrateurRepository.findAll();
    }

    @GetMapping("/{id}")
    public Administrateur getAdminById(@PathVariable Long id) {
        return administrateurRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Administrateur modifierAdmin(@PathVariable Long id,
                                        @RequestBody Administrateur nouveauAdmin) {

        Administrateur admin = administrateurRepository.findById(id).orElse(null);

        if (admin != null) {
            admin.setNom(nouveauAdmin.getNom());
            admin.setPrenom(nouveauAdmin.getPrenom());
            admin.setEmail(nouveauAdmin.getEmail());
            admin.setMotDePasse(nouveauAdmin.getMotDePasse());
            admin.setTelephone(nouveauAdmin.getTelephone());
            admin.setFonction(nouveauAdmin.getFonction());

            return administrateurRepository.save(admin);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerAdmin(@PathVariable Long id) {
        administrateurRepository.deleteById(id);
        return "Administrateur supprimé avec succès";
    }

    @PostMapping("/login")
    public Administrateur login(@RequestParam String email,
                                @RequestParam String motDePasse) {

        return administrateurRepository.findByEmailAndMotDePasse(email, motDePasse);
    }
}