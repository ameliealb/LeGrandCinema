package view;

import java.util.Scanner;

public class ConsolView {
    private Scanner scan;

    public ConsolView(Scanner scan){
        this.scan=scan;

    }
    public void afficher(String texte) {
        System.out.println(texte);
    }
    public String lireTexte(String t) {
        System.out.print(t);
        String saisie = Scanner.nextLine();

        return saisie;
    }

}
