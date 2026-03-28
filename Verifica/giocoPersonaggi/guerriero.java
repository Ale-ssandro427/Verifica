package giocoPersonaggi;

public class guerriero extends personaggio {
    int forza;
    int armatura;

    public guerriero(String nome, int livello, int puntivita, int forza, int armatura) {
        super(nome, livello, puntivita);
        this.forza = forza;
        this.armatura = armatura;
    }

    public void attacca() {
        int danno = 8 + (forza * 2) + livello;
        System.out.println("" + nome + "attacco! danno provocato:" + danno);
    }

    public void difendi() {
        int danni_subiti = 3 + (armatura / 2);

        System.out.println("" + nome + "i danni subito sono:" + danni_subiti);
    }

    public int getintelligenza() {
        return forza;
    }

    public int getmana() {
        return armatura;
    }
}
