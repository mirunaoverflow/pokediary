package Metier;

public class Achat {
    private int utilisateurId;
    private int articleId;
    private boolean actif;


    public Achat(int utilisateurId, int articleId, boolean actif) {
        this.utilisateurId=utilisateurId;
        this.articleId=articleId;
        this.actif=actif;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public int getArticleId() {
        return articleId;
    }

    public void setArticleId(int articleId) {
        this.articleId = articleId;
    }

    public boolean getActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public String toString(){
        String resultat = "utilisateurId : " + this.utilisateurId + "\n" + "articleId : " + this.articleId + "\n" + "actif : " + this.actif;
        return resultat;
    }
}
