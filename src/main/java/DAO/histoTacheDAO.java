package DAO;

import Metier.HistoTache;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class histoTacheDAO extends DAO<HistoTache>{
    private ResultSet rs;


    @Override
    public HistoTache create(HistoTache obj) {
        return obj;
    }


    @Override
    public HistoTache update(HistoTache obj) {
        return obj;
    }


    @Override
    public void delete(HistoTache obj) {
        try {
            String sql = "DELETE FROM histotache WHERE histoTacheId= ?";
            PreparedStatement pstmt = connect.prepareStatement(sql);
            pstmt.setInt(1, obj.getHistoTacheId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public ArrayList<HistoTache> read() {
        ArrayList<HistoTache> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM histotache";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                HistoTache p = new HistoTache(
                        this.rs.getInt("histoTacheId"),
                        this.rs.getDate("dateDebut"),
                        this.rs.getDate("dateAccomplissement"),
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




    public HistoTache readTache(int histoTacheId) {
        HistoTache p = null;
        try {
            String sql = "SELECT * FROM histoTache WHERE histoTacheId = ? ";
            this.rs = this.stmt.executeQuery(sql);

            try (PreparedStatement ps = connect.prepareStatement(sql)) {
                ps.setInt(1, histoTacheId);
            }
            if (this.rs.next()) {
                p = new HistoTache(
                        this.rs.getInt("histoTacheId"),
                        this.rs.getDate("dateDebut"),
                        this.rs.getDate("dateAccomplissement"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getString("description")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    public ArrayList<HistoTache> readByDay(java.sql.Date currentDate, int user){
        HistoTache p = null;
        ArrayList<HistoTache> liste = new ArrayList<>();
        String sql = """
        SELECT *
        FROM histotache
        WHERE dateAccomplissement = ? AND utilisateurId=?
        ORDER BY histoTacheId DESC
    """;

        try (PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setDate(1, currentDate);
            ps.setInt(2, user);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HistoTache h = new HistoTache(
                            rs.getInt("histoTacheId"),
                            rs.getDate("dateDebut"),
                            rs.getDate("dateAccomplissement"),
                            rs.getInt("utilisateurId"),
                            rs.getString("description")
                    );
                    liste.add(h);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

}
