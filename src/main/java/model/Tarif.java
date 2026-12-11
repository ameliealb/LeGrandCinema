package model;

import java.math.BigDecimal;

public class Tarif {
    int idtarif;
    String Libelle;
    BigDecimal prix;

    public Tarif(int idtarif, String libelle, BigDecimal prix) {
        this.idtarif = idtarif;
        Libelle = libelle;
        this.prix = prix;
    }

    public int getIdtarif() {
        return idtarif;
    }

    public void setIdtarif(int idtarif) {
        this.idtarif = idtarif;
    }

    public String getLibelle() {
        return Libelle;
    }

    public void setLibelle(String libelle) {
        Libelle = libelle;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "Tarif{" +
                "idtarif=" + idtarif +
                ", Libelle='" + Libelle + '\'' +
                ", prix=" + prix +
                '}';
    }
}