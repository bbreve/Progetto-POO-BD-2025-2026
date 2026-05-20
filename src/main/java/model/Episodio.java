package model;

public class Episodio {
    private int idEpisodio;
    private String titolo;
    private int numeroEpisodio;
    private int durataMinuti;
    private int numeroStagione;

    public Episodio(int idEpisodio, String titolo, int numeroEpisodio, int durataMinuti, int numeroStagione) {
        this.idEpisodio = idEpisodio;
        this.titolo = titolo;
        this.numeroEpisodio = numeroEpisodio;
        this.durataMinuti = durataMinuti;
        this.numeroStagione = numeroStagione;
    }

    // Getters and Setters
    public int getIdEpisodio() {
        return idEpisodio;
    }

    public void setIdEpisodio(int idEpisodio) {
        this.idEpisodio = idEpisodio;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    public int getDurataMinuti() {
        return durataMinuti;
    }

    public void setDurataMinuti(int durataMinuti) {
        this.durataMinuti = durataMinuti;
    }

    public int getNumeroStagione() {
        return numeroStagione;
    }

    public void setNumeroStagione(int numeroStagione) {
        this.numeroStagione = numeroStagione;
    }
}
