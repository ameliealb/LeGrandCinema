package controller;

import model.Film;
import view.FilmView;

import java.util.Scanner;

public class FilmController {
    private FilmView vue;
    private Scanner scan;

    public FilmController(FilmView vue, Scanner scan) {
        this.vue = vue;
        this.scan = scan;
    }
    public void menu() {
        int choix = 0;
        while (choix != 9) {
            choix = vue.menu();
            try {
                switch (choix) {
                    case 1:
                        this.ajouterFilm();
                        break;
                    case 2:
                        this.modifierFilm();
                        break;
                    case 3:
                        this.supprimerFilm();
                        break;
                    case 4:
                        this.listerFilms();
                        break;
                    case 5:
                        this.rechercherParTitre();
                        break;
                    case 6:
                        this.rechercherParGenre();
                        break;
                    case 9:
                        break;
                    default:
                        afficher("Choix inconnu.");
                }
            } catch () {

                afficher("Refus : " + e.getMessage());
            } catch (SQLException e) {
                afficher("Erreur de base de donnÃ©es : "
            }
        }
    }

}