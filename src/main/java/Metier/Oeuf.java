package Metier;

public class Oeuf {
    private int oeufId;
    private int bonheurRequis;
    private int articleId;
    private int pokemonId;


    public Oeuf(int oeufId, int bonheurRequis, int articleId, int pokemonId) {
        this.oeufId=oeufId;
        this.bonheurRequis=bonheurRequis;
        this.articleId=articleId;
        this.pokemonId=pokemonId;
    }

    public int getOeufId() {
        return oeufId;
    }

    public void setOeufId(int oeufId) {
        this.oeufId = oeufId;
    }

    public int getBonheurRequis() {
        return bonheurRequis;
    }

    public void setBonheurRequis(int bonheurRequis) {
        this.bonheurRequis = bonheurRequis;
    }

    public int getArticleId() {
        return articleId;
    }

    public void setArticleId(int articleId) {
        this.articleId = articleId;
    }

    public int getPokemonId() {
        return pokemonId;
    }

    public void setPokemonId(int pokemonId) {
        this.pokemonId = pokemonId;
    }

    public String toString(){
        String resultat = "Id : " + this.oeufId + "\n" + "Bonheur Requis : " + this.bonheurRequis + "\n" + "articleId : " + this.articleId + "\n"  + "pokemonId : " + this.pokemonId;
        return resultat;
    }
}
