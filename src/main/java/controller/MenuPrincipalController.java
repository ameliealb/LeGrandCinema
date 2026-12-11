package Controller;

import view.ConsolView;

public class MenuPrincipalController {
    private ConsolView consol;
    private FilmController films;
    private SalleController salles;
    private SeanceController seances;
    private ClientController clients;
    private ReservationController reservations;
    private StateController stats;

    public MenuPrincipalController(ConsolView consol, FilmController films, SalleController salles, SeanceController seances, ClientController clients, ReservationController reservations, StateController stats) {
        this.consol = consol;
        this.films = films;
        this.salles = salles;
        this.seances = seances;
        this.clients = clients;
        this.reservations = reservations;
        this.stats = stats;
    }
    public void menuPrincipal() {
        int choix = 0;
        while (choix != 9) {
            choix = console.menuPrincipal();
            switch (choix) {
                case 1:
                    filmController.menu();
                    break;
                case 2:
                    salleController.menu();
                    break;
                case 3:
                    seanceController.menu();
                    break;
                case 4:
                    clientController.menu();
                    break;
                case 5:
                    reservationController.menu();
                    break;
                case 6:
                    statController.menu();
                    break;
                case 9:
                    console.afficher("Au revoir !");
                    break;
                default:
                    console.afficher("Choix inconnu.");
            }