package DAO;

import Metier.Inventaire;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class inventaireDAO extends DAO<Inventaire>{
    private ResultSet rs;


    @Override
    public Inventaire create(Inventaire obj) {

        try {
            String sql = "INSERT INTO inventaire (pokemonId, utilisateurId, bonheur) VALUES (?, ?, ?)";

            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, obj.getPokemonId());
            pstmt.setInt(2, obj.getUtilisateurId());
            pstmt.setInt(3, obj.getBonheur());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }


    @Override
    public Inventaire update(Inventaire obj) {
        return obj;
    }


    @Override
    public void delete(Inventaire obj) {
        return;
    }


    public ArrayList<Inventaire> read() {
        ArrayList<Inventaire> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM inventaire";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Inventaire p = new Inventaire(
                        this.rs.getInt("pokemonId"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getInt("bonheur")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public Inventaire read(int utilisateurId) {
        Inventaire p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM inventaire WHERE utilisateurId = " + utilisateurId);

            if (this.rs.next()) {
                p = new Inventaire(
                        this.rs.getInt("pokemonId"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getInt("bonheur")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    public int getBonheur(int utilisateurId, int pokemonId) {
        int bonheur = 0;
        try {
            this.rs = this.stmt.executeQuery("SELECT bonheur FROM inventaire WHERE utilisateurId = " + utilisateurId + " AND pokemonId = " + pokemonId);
            if (this.rs.next()) {
                bonheur = rs.getInt("bonheur");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bonheur;
    }

    public void setBonheurNouv(int userid, int pokemonid, int newbonheur) {
        try {
            String sql = "UPDATE inventaire SET bonheur = ? WHERE utilisateurId = ? AND pokemonId = ?";
            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, newbonheur);
            pstmt.setInt(2, userid);
            pstmt.setInt(3, pokemonid);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean pokePresent(int userid, int pokemonid) {
        boolean present = false;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM inventaire WHERE utilisateurId = " + userid + " AND pokemonId = " + pokemonid);
            if (this.rs.next()) {
                present = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return present;
    }
}
