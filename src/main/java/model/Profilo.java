package model;

import java.util.ArrayList;
import java.util.List;

public class Profilo {
    private int idProfilo;
    private String nickname;
    private String avatar;
    private TipoProfilo tipo;
    private List<Visualizzazione> visualizzazioni = new ArrayList<>();
    private List<Valutazione> valutazioni = new ArrayList<>();

    public Profilo(int idProfilo, String nickname, String avatar, TipoProfilo tipo) {
        this.idProfilo = idProfilo;
        this.nickname = nickname;
        this.avatar = avatar;
        this.tipo = tipo;
    }
// funzione

    public boolean puoVisualizzare(Contenuto contenuto) {
        if (tipo == TipoProfilo.ADULTO) {
            return true;
        }
        return contenuto.getRatingEta().isAdattoABambino();
    }

    // Getters and Setters
    public int getIdProfilo() {
        return idProfilo;
    }

    public void setIdProfilo(int idProfilo) {
        this.idProfilo = idProfilo;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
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