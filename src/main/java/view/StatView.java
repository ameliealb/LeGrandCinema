package view;

public class StatView {
    private ConsoleView console;
    public StatView(ConsoleView console) {
        this.console = console;
    }
    public int menu() {

        console.afficher("===== STATISTIQUES =====");
        console.afficher("1. Taux de remplissage des sÃ©ances d'un jour");
        console.afficher("9. Retour");
        return console.lireEntier("Votre choix : ");
    }
}