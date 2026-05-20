package model;

import java.util.ArrayList;
import java.util.List;

public class Profilo {
    private int idProfilo;
    private String nome;
    private String avatar;
    private TipoProfilo tipo;
    private List<Visualizzazione> visualizzazioni = new ArrayList<>();
    private List<Valutazione> valutazioni = new ArrayList<>();

    public Profilo(int idProfilo, String nome, String avatar, TipoProfilo tipo) {
        this.idProfilo = idProfilo;
        this.nome = nome;
        this.avatar = avatar;
        this.tipo = tipo;
    }
// funzione

    public boolean puoVisualizzare(Contenuto contenuto) {
        if (this.tipo == TipoProfilo.BAMBINO) {
            return contenuto.getRatingEta() == RatingEta.TUTTI || contenuto.getRatingEta() == RatingEta.ETA_9_PLUS;
        }
        return true; // Adulto può vedere tutto
    }

    // Getters and Setters
    public int getIdProfilo() {
        return idProfilo;
    }

    public void setIdProfilo(int idProfilo) {
        this.idProfilo = idProfilo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public TipoProfilo getTipo() {
        return tipo;
    }

    public void setTipo(TipoProfilo tipo) {
        this.tipo = tipo;
    }

    public List<Visualizzazione> getVisualizzazioni() {
        return visualizzazioni;
    }

    public void setVisualizzazioni(List<Visualizzazione> visualizzazioni) {
        this.visualizzazioni = visualizzazioni;
    }

    public List<Valutazione> getValutazioni() {
        return valutazioni;
    }

    public void setValutazioni(List<Valutazione> valutazioni) {
        this.valutazioni = valutazioni;
    }
}
