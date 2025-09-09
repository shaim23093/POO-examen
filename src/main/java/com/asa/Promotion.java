package com.asa;

import java.time.LocalDate;

public class Promotion {
    private LocalDate date;
    private String raison;
    private double valeur;

    public Promotion(LocalDate date, String raison, double valeur) {
        this.date = date;
        this.raison = raison;
        this.valeur = valeur;
    }

}
