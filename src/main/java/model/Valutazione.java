package model;

import java.time.LocalDate;

public class Valutazione {
    private int idValutazione;
    private int punteggio;
    private String commento;
    private LocalDate data;
    private Profilo profilo;
    private Contenuto contenuto;

    public Valutazione(int idValutazione, int punteggio, String commento, LocalDate data, Profilo profilo, Contenuto contenuto) {
        this.idValutazione = idValutazione;
        setPunteggio(punteggio);
        this.commento = commento;
        this.data = data;
        this.profilo = profilo;
        this.contenuto = contenuto;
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
        if (punteggio < 1 || punteggio > 5) {
            throw new IllegalArgumentException("Il punteggio deve essere compreso tra 1 e 5");
        }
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
