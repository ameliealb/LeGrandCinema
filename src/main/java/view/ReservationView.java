package view;

public class ReservationView {

    private ConsoleView console;
    public ReservationView(ConsoleView console) {
        this.console = console;
    }
    public int menu() {
        console.afficher("");

        console.afficher("===== RESERVATIONS =====");
        console.afficher("1. Réserver");
        console.afficher("2. Annuler une réservation");
        console.afficher("3. Réservations d'un client");
        console.afficher("4. Réservations d'une séance");
        console.afficher("9. Retour");
        return console.lireEntier("Votre choix : ");
    }
}