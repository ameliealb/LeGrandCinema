package model;

public class LigneReservation {
    private Tarif tarif;
    private int quantite;

    public LigneReservation(Tarif tarif, int quantite) {
        this.tarif = tarif;
        this.quantite = quantite;
    }

    public Tarif getTarif() {
        return tarif;
    }

    public void setTarif(Tarif tarif) {
        this.tarif = tarif;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    @Override
    public String toString() {
        return "LigneReservation{" +
                "tarif=" + tarif +
                ", quantite=" + quantite +
                '}';
    }
}