package com.asa;

public class test {
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

    abstract class Travailleur {
        private int id;
        private String nom;
        private String prenom;
        private String email;
        private String telephone;
        private List<Promotion> promotions = new ArrayList<>();
        private List<Pointage> pointages = new ArrayList<>();

        public Travailleur(int id, String nom, String prenom, String email, String telephone) {
            this.id = id;
            this.nom = nom;
            this.prenom = prenom;
            this.email = email;
            this.telephone = telephone;
        }

        public abstract double calculerSalaireMensuel();

        public void ajouterPointage(Pointage pointage) {
            pointages.add(pointage);
        }

        public boolean pointageRouge(LocalDate date) {
            double total = 0;
            for (Pointage p : pointages) {
                if (p.getDate().equals(date)) {
                    double quota = p.getQuota();
                    if (quota <= 0 || quota > 1) {
                        throw new IllegalArgumentException("Quota invalide: " + quota);
                    }
                    total += quota;
                }
            }
            return total == 1;
        }

        public long calculerJoursTravailles(LocalDate debut, LocalDate fin) {
            return pointages.stream()
                    .filter(p -> !p.getDate().isBefore(debut) && !p.getDate().isAfter(fin))
                    .filter(p -> p.getTypeTravail() != TypeTravail.ABS_PAYEE && p.getTypeTravail() != TypeTravail.ABS_NON_PAYEE)
                    .map(Pointage::getDate)
                    .distinct()
                    .count();
        }
    }

    class Salarie extends Travailleur {
        private double salaireMensuel;

        public Salarie(int id, String nom, String prenom, String email, String telephone, double salaireMensuel) {
            super(id, nom, prenom, email, telephone);
            this.salaireMensuel = salaireMensuel;
        }

        @Override
        public double calculerSalaireMensuel() {
            return salaireMensuel;
        }
    }

    class Prestataire extends Travailleur {
        private double tjm;
        private double joursTravailles;

        public Prestataire(int id, String nom, String prenom, String email, String telephone, double tjm, double joursTravailles) {
            super(id, nom, prenom, email, telephone);
            this.tjm = tjm;
            this.joursTravailles = joursTravailles;
        }

        @Override
        public double calculerSalaireMensuel() {
            return tjm * joursTravailles;
        }
    }

    class Promotion {
        private LocalDate date;
        private String raison;
        private double valeur;

        public Promotion(LocalDate date, String raison, double valeur) {
            this.date = date;
            this.raison = raison;
            this.valeur = valeur;
        }
    }

    class Pointage {
        private LocalDate date;
        private TypeTravail typeTravail;
        private double quota;
        private String description;
        private String couleur;

        public Pointage(LocalDate date, TypeTravail typeTravail, double quota, String description, String couleur) {
            this.date = date;
            this.typeTravail = typeTravail;
            this.quota = quota;
            this.description = description;
            this.couleur = couleur;
        }

        public LocalDate getDate() {
            return date;
        }

        public double getQuota() {
            return quota;
        }

        public TypeTravail getTypeTravail() {
            return typeTravail;
        }
    }

    enum TypeTravail {
        ENSEIGNEMENT,
        ADMINISTRATION,
        COMMUNICATION,
        RD,
        ABS_PAYEE,
        ABS_NON_PAYEE
    }

}
