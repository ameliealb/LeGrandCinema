package view;

import java.util.Scanner;

public class FilmView {
    private Scanner scan;

    public Saisie(Scanner scan){
        this.scan = scan;
    }

    public String questionRetourString(String s){
        System.out.println(s);
        String reponse=this.scan.nextLine();
        return reponse;
    }

    public void message(String s){
        System.out.println(s);
    }

    public int menu(){
        System.out.println("=====FILMS=====");
        System.out.println("1. Ajouter un film ");
        System.out.println("2. Modifier un film ");
        System.out.println("3. Supprimer un film ");
        System.out.println("4. Lister les films ");
        System.out.println("5. Rechercher par titre ");
        System.out.println("6. Rechercher par genre ");
        System.out.println("9. Retour ");
        System.out.println("Quel est votre choix ? ");
        int res = this.scan.nextInt();
        this.scan.nextLine();
        return res;
    }


}