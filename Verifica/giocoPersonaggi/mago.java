package giocoPersonaggi;

public class mago extends personaggio {
    int intelligenza;
    int mana;

    public mago(String nome, int livello, int puntivita, int intelligenza, int mana) {
        super(nome, livello, puntivita);
        this.intelligenza = intelligenza;
        this.mana = mana;
    }

    public void attacca() {
        int danno = 5 + (intelligenza * 2) + livello;
        int costo_mana = 7 + livello;
        System.out.println(
                "" + nome + "attacco! danno provocato:" + danno + "è stato consumato il seguemte mana:" + costo_mana);
    }

    public void difendi() {
        int danni_subiti = 4 + (mana / 2);
        int costo_mana = 5 + livello;
        System.out.println(
                "" + nome + "i danni subito sono:" + danni_subiti + "è stato consumato il seguemte mana:" + costo_mana);
    }

    public int getintelligenza() {
        return intelligenza;
    }

    public int getmana() {
        return mana;
    }
}
