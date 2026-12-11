package model;

public class Salle {
    private int idSalle;
    private String nom;
    private int capacite;
    private Equipement equipement;

    public Salle(int idSalle, String nom, int capacite, Equipement equipement) {
        this.idSalle = idSalle;
        this.nom = nom;
        this.capacite = capacite;
        this.equipement = equipement;
    }

    public int getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public Equipement getEquipement() {
        return equipement;
    }

    public void setEquipement(Equipement equipement) {
        this.equipement = equipement;
    }

    @Override
    public String toString() {
        return "Salle{" +
                "idSalle=" + idSalle +
                ", nom='" + nom + '\'' +
                ", capacite=" + capacite +
                ", equipement=" + equipement +
                '}';
    }
}