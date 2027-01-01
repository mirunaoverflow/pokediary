package Metier;

public class Utilisateur {
    private int utilisateurId;
    private String pseudo;
    private int nbPoints;
    private String mdp;
    private int pokemonAfficheId;


    public Utilisateur(int utilisateurId, String pseudo, int nbPoints, String mdp, int pokemonAfficheId) {
        this.utilisateurId = utilisateurId;
        this.pseudo = pseudo;
        this.nbPoints = nbPoints;
        this.mdp = mdp;
        this.pokemonAfficheId = pokemonAfficheId;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public int getNbPoints() {
        return nbPoints;
    }

    public void setNbPoints(int nbPoints) {
        this.nbPoints = nbPoints;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public int getPokemonAfficheId() {
        return pokemonAfficheId;
    }

    public void setPokemonAfficheId(int pokemonAfficheId) {
        this.pokemonAfficheId = pokemonAfficheId;
    }

    public String toString(){
        String resultat = "Id : " + this.utilisateurId + "\n" + "Pseudo : " + this.pseudo + "\n" + "Nombre de points : " + this.nbPoints + "\n" + "Mot de passe : " + this.mdp;
        return resultat;
    }
}
