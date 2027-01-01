package Metier;

import java.sql.Date;
import java.time.LocalDate;

public class Journal {
    private int journalId;
    private int utilisateurId;
    private int emotionId;
    private Date dateJournal;
    private String entree;

    public Journal() {
        this.dateJournal = Date.valueOf(LocalDate.now());
    }

    public Journal(int journalId, int utilisateurId, int emotionId, Date dateJournal, String entree){
        this.journalId = journalId;
        this.utilisateurId = utilisateurId;
        this.emotionId = emotionId;
        this.dateJournal = dateJournal;
        this.entree = entree;
    }

    public int getJournalId() {
        return journalId;
    }

    public void setJournalId(int journalId) {
        this.journalId = journalId;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public int getEmotionId() {
        return emotionId;
    }

    public void setEmotionId(int emotionId) {
        this.emotionId = emotionId;
    }

    public Date getDateJournal() {
        return dateJournal;
    }

    public void setDateJournal(Date dateJournal) {
        this.dateJournal = dateJournal;
    }

    public String getEntree() {
        return entree;
    }

    public void setEntree(String entree) {
        this.entree = entree;
    }

    public String toString(){
        String resultat = this.dateJournal + "\n" + this.entree ;
        return resultat;
    }
}
