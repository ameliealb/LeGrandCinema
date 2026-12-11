package model;

import java.time.LocalDate;

public class Seance {
    private int idSeance;
    private Film film;
    private Salle salle;
    private LocalDate debut;
    private LocalDate fin;
    private String version;
    private int placeslibres;

    public Seance(int idSeance, Film film, Salle salle, LocalDate debut, LocalDate fin, String version, int placeslibres) {
        this.idSeance = idSeance;
        this.film = film;
        this.salle = salle;
        this.debut = debut;
        this.fin = fin;
        this.version = version;
        this.placeslibres = placeslibres;
    }

    public int getIdSeance() {
        return idSeance;
    }

    public void setIdSeance(int idSeance) {
        this.idSeance = idSeance;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public LocalDate getDebut() {
        return debut;
    }

    public void setDebut(LocalDate debut) {
        this.debut = debut;
    }

    public LocalDate getFin() {
        return fin;
    }

    public void setFin(LocalDate fin) {
        this.fin = fin;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public int getPlaceslibres() {
        return placeslibres;
    }

    public void setPlaceslibres(int placeslibres) {
        this.placeslibres = placeslibres;
    }

    @Override
    public String toString() {
        return "Seance{" +
                "idSeance=" + idSeance +
                ", film=" + film +
                ", salle=" + salle +
                ", debut=" + debut +
                ", fin=" + fin +
                ", version='" + version + '\'' +
                ", placeslibres=" + placeslibres +
                '}';
    }
}