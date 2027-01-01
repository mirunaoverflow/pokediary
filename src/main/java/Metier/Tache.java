package Metier;

import java.sql.Date;

public class Tache {
    private int tacheId;
    private Date dateDebut;
    private int points;
    private int utilisateurId;
    private String description;

    public Tache(int tacheId, Date dateDebut, int points, int utilisateurId, String description) {
        this.tacheId = tacheId;
        this.dateDebut = dateDebut;
        this.points = points;
        this.utilisateurId = utilisateurId;
        this.description = description;
    }

    public int getTacheId() {
        return tacheId;
    }
    public void setTacheId(int tacheId) {
        this.tacheId = tacheId;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString(){ // utile pour l affichage des taches
        String resultat = this.description +   "  (" + this.points + "points)" + "\n";
        return resultat;
    }
}
