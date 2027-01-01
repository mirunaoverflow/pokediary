package DAO;

import Metier.Utilisateur;
import bdd.DatabaseConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class utilisateurDAO extends DAO<Utilisateur> {
    private ResultSet rs;


    @Override
    public Utilisateur create(Utilisateur obj) {
        try {
            String sql = "INSERT INTO utilisateur (pseudo, nbPoints, mdp, pokemonAfficheId) VALUES (?, ?, ?, ?)";

            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setString(1, obj.getPseudo());
            pstmt.setInt(2, obj.getNbPoints());
            pstmt.setString(3, obj.getMdp());
            pstmt.setInt(4, obj.getPokemonAfficheId());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }


    @Override
    public Utilisateur update(Utilisateur obj) {
        return obj;
    }

    public void setNbPointsNouv(int userid, int newuserpoints) {
        try {
            String sql = "UPDATE utilisateur SET nbPoints = ? WHERE utilisateurId = ? ";
            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, newuserpoints);
            pstmt.setInt(2, userid);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setPokemonAfficheIdNouv(int userid, int newpokeid) {
        try {
            String sql = "UPDATE utilisateur SET pokemonAfficheId = ? WHERE utilisateurId = ? ";
            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, newpokeid);
            pstmt.setInt(2, userid);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Utilisateur obj) {
        return;
    }


    public ArrayList<Utilisateur> read() {
        ArrayList<Utilisateur> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM utilisateur";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Utilisateur p = new Utilisateur(
                        this.rs.getInt("utilisateurId"),
                        this.rs.getString("pseudo"),
                        this.rs.getInt("nbPoints"),
                        this.rs.getString("mdp"),
                        this.rs.getInt("pokemonAfficheId")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public Utilisateur read(int id) {
        Utilisateur p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM utilisateur WHERE utilisateurId = " + id);

            if (this.rs.next()) {
                p = new Utilisateur(
                        this.rs.getInt("utilisateurId"),
                        this.rs.getString("pseudo"),
                        this.rs.getInt("nbPoints"),
                        this.rs.getString("mdp"),
                        this.rs.getInt("pokemonAfficheId")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    public int getNbPointsByUserId(int userId) {
        int nbPoints = 0;

        String sql = "SELECT nbPoints FROM utilisateur WHERE utilisateurId = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                nbPoints = rs.getInt("nbPoints");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return nbPoints;
    }

    public int getPokemonAfficheIdByUserId(int userId) {
        int pokeId = 6;

        String sql = "SELECT pokemonAfficheId FROM utilisateur WHERE utilisateurId = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                pokeId = rs.getInt("pokemonAfficheId");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pokeId;
    }


    public Utilisateur findByNomCompte(String pseudo) {
        Utilisateur utilisateur = null;

        String sql = "SELECT * FROM utilisateur WHERE pseudo = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setString(1, pseudo);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                utilisateur = new Utilisateur(
                        rs.getInt("utilisateurId"),
                        rs.getString("pseudo"),
                        rs.getInt("nbPoints"),
                        rs.getString("mdp"),
                        rs.getInt("pokemonAfficheId")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return utilisateur;
    }
}


