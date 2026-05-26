package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private int idAccount;
    private String nome;
    private String cognome;
    private String email;
    private String passwordHash;
    private LocalDate dataNascita;
    private LocalDate dataRegistrazione;
    private StatoAccount stato;
    private Abbonamento abbonamento;
    private List<Profilo> profili = new ArrayList<>();

    public Account(int idAccount, String nome, String cognome, String email, String passwordHash, LocalDate dataNascita, LocalDate dataRegistrazione, StatoAccount stato) {
        this.idAccount = idAccount;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.passwordHash = passwordHash;
        this.dataNascita = dataNascita;
        this.dataRegistrazione = dataRegistrazione;
        this.stato = stato;
    }

    //FUNZIONI

    public void aggiungiProfilo(Profilo profilo) {
        if (puoCreareProfilo()) {
            this.profili.add(profilo);
        }
    }

    public void rimuoviProfilo(Profilo profilo) {
        this.profili.remove(profilo);
    }

    public boolean puoCreareProfilo() {
        if (abbonamento == null) return false;
        return profili.size() < abbonamento.getMaxProfili();
    }

    public boolean haVisualizzazioniDisponibili(LocalDate data) {
        if (abbonamento == null) return false;
        int limite = abbonamento.getMaxVisualizzazioniGiornaliere();
        if (limite < 0) return true; // Premium: illimitate
        return getVisualizzazioniGiornaliere(data) < limite;
    }

    public long getVisualizzazioniGiornaliere(LocalDate data) {
        long count = 0;
        for (Profilo p : profili) {
            count += p.getVisualizzazioni().stream()
                    .filter(v -> v.getDataOra().toLocalDate().isEqual(data))
                    .count();
        }
        return count;
    }

    public void cambiaAbbonamento(Abbonamento nuovoAbbonamento) {
        this.abbonamento = nuovoAbbonamento;
    }

    public void eliminaAccount() {
        this.stato = StatoAccount.ELIMINATO;
    }

    // Getters e Setters

    public int getIdAccount() {
        return idAccount;
    }

    public void setIdAccount(int idAccount) {
        this.idAccount = idAccount;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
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

    public LocalDate getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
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
