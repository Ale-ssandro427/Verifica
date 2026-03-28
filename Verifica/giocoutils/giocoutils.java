package giocoutils;

import giocoPersonaggi.personaggio;
import java.util.List;

public class giocoutils {
    public static void stampastato(List<personaggio> personaggi) {
        for (personaggio p : personaggi) {
            System.out.println(p);

        }
    }
}
