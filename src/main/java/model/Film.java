package model;

import java.time.LocalDate;

public class Film extends Contenuto {
    private int durataMinuti;

    public Film(int idContenuto, String titolo, String descrizione, LocalDate annoRilascio, RatingEta ratingEta, int durataMinuti) {
        super(idContenuto, titolo, descrizione, annoRilascio, ratingEta);
        this.durataMinuti = durataMinuti;
    }

    // Getters and Setters
    public int getDurataMinuti() {
        return durataMinuti;
    }

    public void setDurataMinuti(int durataMinuti) {
        this.durataMinuti = durataMinuti;
    }
}
