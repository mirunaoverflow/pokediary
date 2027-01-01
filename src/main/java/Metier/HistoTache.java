package Metier;

import java.sql.Date;
import java.time.temporal.ChronoUnit;

public class HistoTache {
    private int histoTacheId;
    private Date dateDebut;
    private Date dateAccomplissement;
    private int utilisateurId;
    private String description;

    public HistoTache(int histoTacheId, Date dateDebut, Date dateAccomplissement, int utilisateurId, String description) {
        this.histoTacheId = histoTacheId;
        this.dateDebut = dateDebut;
        this.dateAccomplissement = dateAccomplissement;
        this.utilisateurId = utilisateurId;
        this.description = description;
    }

    public int getHistoTacheId() {
        return histoTacheId;
    }

    public void setHistoTacheId(int histoTacheId) {
        this.histoTacheId = histoTacheId;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateAccomplissement() {
        return dateAccomplissement;
    }

    public void setDateAccomplissement(Date dateAccomplissement) {
        this.dateAccomplissement = dateAccomplissement;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int journalId) {
        this.utilisateurId = utilisateurId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString(){ // utile pour l affichage des taches
        long dureeTache = ChronoUnit.DAYS.between(
                this.getDateDebut().toLocalDate(),
                this.getDateAccomplissement().toLocalDate());
        String day = " day";
        if (dureeTache!=1){
            day = " days";
        }
        return this.description + " (took "+ dureeTache + day +" to finish)" + "\n";
    }
}
