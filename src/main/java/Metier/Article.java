package Metier;

public class Article {
    private int articleId;
    private String nomArticle;
    private String cheminSpriteArt;


    public Article(int articleId, String nomArticle, String cheminSpriteArt) {
        this.articleId=articleId;
        this.nomArticle=nomArticle;
        this.cheminSpriteArt=cheminSpriteArt;
    }

    public int getArticleId() {
        return articleId;
    }

    public void setArticleId(int articleId) {
        this.articleId = articleId;
    }

    public String getNomArticle() {
        return nomArticle;
    }

    public void setNomArticle(String nomArticle) {
        this.nomArticle = nomArticle;
    }

    public String getCheminSpriteArt() {
        return cheminSpriteArt;
    }

    public void setCheminSpriteArt(String cheminSpriteArt) {
        this.cheminSpriteArt = cheminSpriteArt;
    }

    public String toString(){
        String resultat = "Id : " + this.articleId + "\n" + "Nom Article : " + this.nomArticle;
        return resultat;
    }
}
