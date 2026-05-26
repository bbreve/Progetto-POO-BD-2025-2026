package model;

import java.time.LocalDate;

public class Abbonamento {
    private int idAbbonamento;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private TipoAbbonamento tipo;
    private StatoAbbonamento stato;

    public Abbonamento(int idAbbonamento, TipoAbbonamento tipo, LocalDate dataInizio, LocalDate dataFine, StatoAbbonamento stato) {
        this.idAbbonamento = idAbbonamento;
        this.tipo = tipo;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.stato = stato;
    }

    // Funzioni

    public boolean isAttivo() {
        return this.stato == StatoAbbonamento.ATTIVO && (dataFine == null || dataFine.isAfter(LocalDate.now()));
    }

    public double getPrezzoMensile() {
        return tipo.getPrezzoMensile();
    }

    public int getMaxProfili() {
        return tipo.getMaxProfili();
    }

    public int getMaxVisualizzazioniGiornaliere() {
        return tipo.getMaxVisualizzazioniGiornaliere();
    }


    // Getters and Setters
    public int getIdAbbonamento() {
        return idAbbonamento;
    }

    public void setIdAbbonamento(int idAbbonamento) {
        this.idAbbonamento = idAbbonamento;
    }

    public TipoAbbonamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoAbbonamento tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public StatoAbbonamento getStato() {
        return stato;
    }

    public void setStato(StatoAbbonamento stato) {
        this.stato = stato;
    }
}