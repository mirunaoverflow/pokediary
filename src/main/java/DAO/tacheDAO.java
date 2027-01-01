package DAO;

import Metier.HistoTache;
import Metier.Tache;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class tacheDAO extends DAO<Tache>{
    private ResultSet rs;


    @Override
    public Tache create(Tache obj) {
        try {
            String sql = "INSERT INTO tache (dateDebut, points, utilisateurId, description) VALUES (?, ?, ?, ?)";

            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setDate(1, obj.getDateDebut());
            pstmt.setInt(2, obj.getPoints());
            pstmt.setInt(3, obj.getUtilisateurId());
            pstmt.setString(4, obj.getDescription());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }


    @Override
    public Tache update(Tache obj) {
        return obj;
    }


    @Override
    public void delete(Tache obj) {
        try {
            String sql = "DELETE FROM tache WHERE tacheId = ?";
            PreparedStatement pstmt = connect.prepareStatement(sql);
            pstmt.setInt(1, obj.getTacheId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public ArrayList<Tache> read() {
        ArrayList<Tache> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM tache";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Tache p = new Tache(
                        this.rs.getInt("tacheId"),
                        this.rs.getDate("dateDebut"),
                        this.rs.getInt("points"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getString("description")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public ArrayList<Tache> read(int utilisateurId) {
        ArrayList<Tache> liste = new ArrayList<>();
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM tache WHERE utilisateurId = " + utilisateurId);

            while (this.rs.next()) {
                Tache p = new Tache(
                        this.rs.getInt("tacheId"),
                        this.rs.getDate("dateDebut"),
                        this.rs.getInt("points"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getString("description")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }


    public Tache readTache(int tacheId) {
        Tache p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM tache WHERE tacheId = " + tacheId);

            if (this.rs.next()) {
                p = new Tache(
                        this.rs.getInt("tacheId"),
                        this.rs.getDate("dateDebut"),
                        this.rs.getInt("points"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getString("description")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}
