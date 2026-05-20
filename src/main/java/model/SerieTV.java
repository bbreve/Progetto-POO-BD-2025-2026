package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SerieTV extends Contenuto {
    private int numeroStagioni;
    private List<Episodio> episodi = new ArrayList<>();

    public SerieTV(int idContenuto, String titolo, String descrizione, LocalDate annoRilascio, RatingEta ratingEta, int numeroStagioni) {
        super(idContenuto, titolo, descrizione, annoRilascio, ratingEta);
        this.numeroStagioni = numeroStagioni;
    }

    public void aggiungiEpisodio(Episodio episodio) {
        this.episodi.add(episodio);
    }

    public void rimuoviEpisodio(Episodio episodio) {
        this.episodi.remove(episodio);
    }

    // Getters and Setters
    public int getNumeroStagioni() {
        return numeroStagioni;
    }

    public void setNumeroStagioni(int numeroStagioni) {
        this.numeroStagioni = numeroStagioni;
    }

    public List<Episodio> getEpisodi() {
        return episodi;
    }

    public void setEpisodi(List<Episodio> episodi) {
        this.episodi = episodi;
    }
}
