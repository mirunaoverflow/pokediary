package Metier;

public class Pokemon {
    private int pokemonId;
    private String nom;
    private int bonheurMax;
    private String cheminSpritePoke;
    private int evolutionId;


    public Pokemon(int pokemonId, String nom, int bonheurMax, String cheminSpritePoke, int evolutionId) {
        this.pokemonId=pokemonId;
        this.nom = nom;
        this.bonheurMax = bonheurMax;
        this.cheminSpritePoke = cheminSpritePoke;
        this.evolutionId = evolutionId;
    }


    public int getId() {
        return pokemonId;
    }


    public void setId(int id) {
        this.pokemonId = id;
    }


    public String getNom() {
        return nom;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }


    public int getBonheurMax() {
        return bonheurMax;
    }

    public void setBonheurMax(int bonheurMax) {
        this.bonheurMax = bonheurMax;
    }

    public String getCheminSpritePoke() {
        return cheminSpritePoke;
    }

    public void setCheminSpritePoke(String cheminSpritePoke) {
        this.cheminSpritePoke = cheminSpritePoke;
    }

    public int getEvolutionId() {
        return evolutionId;
    }

    public void setEvolutionId(int evolutionId) {
        this.evolutionId = evolutionId;
    }



    public String toString() {
        String resultat = "Id : " + this.pokemonId + "\n" + "Nom : " + this.nom + "\n"  + "Bonheur Max : " + this.bonheurMax + "\n" + "evolutionId : " + this.evolutionId;
        return resultat;
    }
}
