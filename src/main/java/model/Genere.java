package model;

public class Genere {
    private int idGenere;
    private String nome;

    public Genere(int idGenere, String nome) {
        this.idGenere = idGenere;
        this.nome = nome;
    }

    // Getters and Setters
    public int getIdGenere() {
        return idGenere;
    }

    public void setIdGenere(int idGenere) {
        this.idGenere = idGenere;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
