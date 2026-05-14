package com.example.gestionstage.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "entretiens")
public class Entretien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateEntretien;
    private LocalTime heure;
    private String lieu;
    private String resultat;
    private String remarque;

    @ManyToOne
    @JoinColumn(name = "demande_id")
    private DemandeStage demandeStage;

    public Entretien() {
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDateEntretien() {
        return dateEntretien;
    }

    public void setDateEntretien(LocalDate dateEntretien) {
        this.dateEntretien = dateEntretien;
    }

    public LocalTime getHeure() {
        return heure;
    }

    public void setHeure(LocalTime heure) {
        this.heure = heure;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public String getResultat() {
        return resultat;
    }

    public void setResultat(String resultat) {
        this.resultat = resultat;
    }

    public String getRemarque() {
        return remarque;
    }

    public void setRemarque(String remarque) {
        this.remarque = remarque;
    }

    public DemandeStage getDemandeStage() {
        return demandeStage;
    }

    public void setDemandeStage(DemandeStage demandeStage) {
        this.demandeStage = demandeStage;
    }
}