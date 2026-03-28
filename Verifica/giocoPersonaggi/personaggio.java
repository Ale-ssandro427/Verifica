package giocoPersonaggi;

public abstract class personaggio {
    String nome;
    int livello;
    int puntivita;

    public personaggio(String nome, int livello, int puntivita) {
        this.nome = nome;
        this.livello = livello;
        this.puntivita = puntivita;

    }

    public abstract void attacca();

    public abstract void difendi();

    public String Getnome() {
        return nome;
    }

    public int Getlivello() {
        return livello;
    }

    public int Getpuntivita() {
        return puntivita;
    }
}
