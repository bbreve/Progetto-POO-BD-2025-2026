package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Contenuto {
    private int idContenuto;
    private String titolo;
    private String descrizione;
    private LocalDate annoRilascio;
    private RatingEta ratingEta;
    private List<Genere> generi = new ArrayList<>();
    private List<Valutazione> valutazioni = new ArrayList<>();

    public Contenuto(int idContenuto, String titolo, String descrizione, LocalDate annoRilascio, RatingEta ratingEta) {
        this.idContenuto = idContenuto;
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.annoRilascio = annoRilascio;
        this.ratingEta = ratingEta;
    }

    public void aggiungiGenere(Genere genere) {
        this.generi.add(genere);
    }

    public void rimuoviGenere(Genere genere) {
        this.generi.remove(genere);
    }

    // Getters and Setters
    public int getIdContenuto() {
        return idContenuto;
    }

    public void setIdContenuto(int idContenuto) {
        this.idContenuto = idContenuto;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDate getAnnoRilascio() {
        return annoRilascio;
    }

    public void setAnnoRilascio(LocalDate annoRilascio) {
        this.annoRilascio = annoRilascio;
    }

    public RatingEta getRatingEta() {
        return ratingEta;
    }

    public void setRatingEta(RatingEta ratingEta) {
        this.ratingEta = ratingEta;
    }

    public List<Genere> getGeneri() {
        return generi;
    }

    public void setGeneri(List<Genere> generi) {
        this.generi = generi;
    }

    public List<Valutazione> getValutazioni() {
        return valutazioni;
    }

    public void setValutazioni(List<Valutazione> valutazioni) {
        this.valutazioni = valutazioni;
    }
}
