package model;

import java.time.LocalDateTime;

public class Visualizzazione {
    private int idVisualizzazione;
    private LocalDateTime dataOra;
    private int minuto;
    private boolean completato;

    public Visualizzazione(int idVisualizzazione, LocalDateTime dataOra, int minuto, boolean completato) {
        this.idVisualizzazione = idVisualizzazione;
        this.dataOra = dataOra;
        this.minuto = minuto;
        this.completato = completato;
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
}
