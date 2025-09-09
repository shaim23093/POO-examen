package com.asa;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Travailleur {
        private int id;
        private String nom;
        private String prenom;
        private String email;
        private String telephone;
        private List<Promotion> promotion =new ArrayList<>();
        private List<Pointage>pointage =new ArrayList<>();

    public Travailleur(int id, String nom, String prenom, String email, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
    }
    public abstract double calculerSalaireMensuel();

  }

