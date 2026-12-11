package model;

public class Film {
    private int idFilm;
    private String titre;
    private int dureeMin;
    private String genre;
    private String realisateur;
    private Classification classification;

    // Pour créer un nouveau film (l'id sera donné par MySQL)
    public Film(String titre, int dureeMin, String genre, String realisateur, Classification classification) {
        this.titre = titre;
        this.dureeMin = dureeMin;
        this.genre = genre;
        this.realisateur = realisateur;
        this.classification = classification;
    }

    // Pour un film lu depuis la base (avec son id)
    public Film(int idFilm, String titre, int dureeMin, String genre, String realisateur, Classification classification) {
        this.idFilm = idFilm;
        this.titre = titre;
        this.dureeMin = dureeMin;
        this.genre = genre;
        this.realisateur = realisateur;
        this.classification = classification;
    }

    public int getIdFilm() { return idFilm; }
    public void setIdFilm(int idFilm) { this.idFilm = idFilm; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public int getDureeMin() { return dureeMin; }
    public void setDureeMin(int dureeMin) { this.dureeMin = dureeMin; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getRealisateur() { return realisateur; }
    public void setRealisateur(String realisateur) { this.realisateur = realisateur; }

    public Classification getClassification() { return classification; }
    public void setClassification(Classification classification) { this.classification = classification; }

    @Override
    public String toString() {
        return "Film{" +
                "idFilm=" + idFilm +
                ", titre='" + titre + '\'' +
                ", dureeMin=" + dureeMin +
                ", genre='" + genre + '\'' +
                ", realisateur='" + realisateur + '\'' +
                ", classification=" + classification +
                '}';
    }
}