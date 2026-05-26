package model;

public enum TipoAbbonamento {
    FREE(0.0, 1, 2),
    PLUS(9.99, 4, 10),
    PREMIUM(19.99, 4, -1); // -1 per visualizzazioni illimitate

    private final double prezzoMensile;
    private final int maxProfili;
    private final int maxVisualizzazioniGiornaliere;

    TipoAbbonamento(double prezzoMensile, int maxProfili, int maxVisualizzazioniGiornaliere) {
        this.prezzoMensile = prezzoMensile;
        this.maxProfili = maxProfili;
        this.maxVisualizzazioniGiornaliere = maxVisualizzazioniGiornaliere;
    }

    public double getPrezzoMensile() {
        return prezzoMensile;
    }

    public int getMaxProfili() {
        return maxProfili;
    }

    public int getMaxVisualizzazioniGiornaliere() {
        return maxVisualizzazioniGiornaliere;
    }
}
