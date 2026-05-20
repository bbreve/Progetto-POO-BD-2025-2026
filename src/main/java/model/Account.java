package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private int idAccount;
    private String email;
    private String passwordHash;
    private LocalDate dataRegistrazione;
    private StatoAccount stato;
    private Abbonamento abbonamento;
    private List<Profilo> profili = new ArrayList<>();

    public Account(int idAccount, String email, String passwordHash, LocalDate dataRegistrazione, StatoAccount stato) {
        this.idAccount = idAccount;
        this.email = email;
        this.passwordHash = passwordHash;
        this.dataRegistrazione = dataRegistrazione;
        this.stato = stato;
    }

    //FUNZIONI

    public void aggiungiProfilo(Profilo profilo) {
        this.profili.add(profilo);
    }

    public void rimuoviProfilo(Profilo profilo) {
        this.profili.remove(profilo);
    }

    // Getters e Setters

    public int getIdAccount() {
        return idAccount;
    }

    public void setIdAccount(int idAccount) {
        this.idAccount = idAccount;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public LocalDate getDataRegistrazione() {
        return dataRegistrazione;
    }

    public void setDataRegistrazione(LocalDate dataRegistrazione) {
        this.dataRegistrazione = dataRegistrazione;
    }

    public StatoAccount getStato() {
        return stato;
    }

    public void setStato(StatoAccount stato) {
        this.stato = stato;
    }

    public Abbonamento getAbbonamento() {
        return abbonamento;
    }

    public void setAbbonamento(Abbonamento abbonamento) {
        this.abbonamento = abbonamento;
    }

    public List<Profilo> getProfili() {
        return profili;
    }

    public void setProfili(List<Profilo> profili) {
        this.profili = profili;
    }
}
