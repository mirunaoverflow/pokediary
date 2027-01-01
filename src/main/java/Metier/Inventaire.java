package Metier;

public class Inventaire {
    private int utilisateurId;
    private int pokemonId;
    private int bonheur;

    public Inventaire(int pokemonId, int utilisateurId,  int bonheur) {
        this.pokemonId = pokemonId;
        this.utilisateurId = utilisateurId;
        this.bonheur = bonheur;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public int getPokemonId() {
        return pokemonId;
    }

    public void setPokemonId(int pokemonId) {
        this.pokemonId = pokemonId;
    }

    public int getBonheur() {
        return bonheur;
    }

    public void setBonheur(int bonheur) {
        this.bonheur = bonheur;
    }

    public String toString(){
        String resultat = "utilisateurId : " + this.utilisateurId + "\n" + "pokemonId : " + this.pokemonId + "\n" + "Bonheur : " + this.bonheur;
        return resultat;
    }
}
