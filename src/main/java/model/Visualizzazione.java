package model;

import java.time.LocalDateTime;

public class Visualizzazione {
    private int idVisualizzazione;
    private LocalDateTime dataOra;
    private int minuto;
    private boolean completato;
    private Profilo profilo;
    private Contenuto contenuto;

    public Visualizzazione(int idVisualizzazione, LocalDateTime dataOra, int minuto, boolean completato, Profilo profilo, Contenuto contenuto) {
        this.idVisualizzazione = idVisualizzazione;
        this.dataOra = dataOra;
        this.minuto = minuto;
        this.completato = completato;
        this.profilo = profilo;
        this.contenuto = contenuto;
    }

    public void aggiornaMinuto(int minuto) {
        this.minuto = minuto;
    }

    public void segnaCompletato() {
        this.completato = true;
    }

    public void terminaVisione() {
        // Logica per terminare la visione, se necessaria
    }

    // Getters and Setters
    public int getIdVisualizzazione() {
        return idVisualizzazione;
    }

    public void setIdVisualizzazione(int idVisualizzazione) {
        this.idVisualizzazione = idVisualizzazione;
    }

    public LocalDateTime getDataOra() {
        return dataOra;
    }

    public void setDataOra(LocalDateTime dataOra) {
        this.dataOra = dataOra;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public boolean isCompletato() {
        return completato;
    }

    public void setCompletato(boolean completato) {
        this.completato = completato;
    }

    public Profilo getProfilo() {
        return profilo;
    }

    public void setProfilo(Profilo profilo) {
        this.profilo = profilo;
    }

    public Contenuto getContenuto() {
        return contenuto;
    }

    public void setContenuto(Contenuto contenuto) {
        this.contenuto = contenuto;
    }
}
