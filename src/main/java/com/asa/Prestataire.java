package com.asa;

public class Prestataire extends Travailleur {
    private double tjm;
    private double joursTravailles;

    public Prestataire(int id, String nom, String prenom, String email, String telephone, double tjm, double joursTravailles) {
        super(id, nom, prenom, email, telephone);
        this.tjm = tjm;
        this.joursTravailles = joursTravailles;
    }

    @Override
    public double calculerSalaireMensuel() {
        return 0;
    }
}