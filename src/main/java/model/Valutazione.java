package model;

import java.time.LocalDate;

public class Valutazione {
    private int idValutazione;
    private int punteggio;
    private String commento;
    private LocalDate data;

    public Valutazione(int idValutazione, int punteggio, String commento, LocalDate data) {
        this.idValutazione = idValutazione;
        this.punteggio = punteggio;
        this.commento = commento;
        this.data = data;
    }

    // Getters and Setters
    public int getIdValutazione() {
        return idValutazione;
    }

    public void setIdValutazione(int idValutazione) {
        this.idValutazione = idValutazione;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio) {
        this.punteggio = punteggio;
    }

    public String getCommento() {
        return commento;
    }

    public void setCommento(String commento) {
        this.commento = commento;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}
