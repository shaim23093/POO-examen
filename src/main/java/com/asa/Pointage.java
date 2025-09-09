package com.asa;

import java.time.LocalDate;

public class Pointage {
    private LocalDate date;
    private enum TypeTravail {
        ENSEIGNEMENT,
        ADMINISTRATION,
        COMMUNICATION,
        RD,
        ABS_PAYEE,
        ABS_NON_PAYEE
    }
    private double quota;
    private String description;

    public LocalDate getDate() {
        return date;
    }
}
