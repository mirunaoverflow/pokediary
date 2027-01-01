package DAO;

import Metier.Achat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class achatDAO extends DAO<Achat>{
    private ResultSet rs;
    private PreparedStatement ps;


    @Override
    public Achat create(Achat obj) {
        try {
            String sql = "INSERT INTO achat (utilisateurId, articleId, actif) VALUES (?, ?, ?)";

            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, obj.getUtilisateurId());
            pstmt.setInt(2, obj.getArticleId());
            pstmt.setBoolean(3, obj.getActif());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }


    @Override
    public Achat update(Achat obj) {
        return obj;
    }


    @Override
    public void delete(Achat obj) {
        return;
    }


    public ArrayList<Achat> read() {
        ArrayList<Achat> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM achat";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Achat p = new Achat(
                        this.rs.getInt("utilisateurId"),
                        this.rs.getInt("articleId"),
                        this.rs.getBoolean("actif")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public boolean articlePresent(int userId, int articleId){
        boolean present = false;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM achat WHERE utilisateurId = " + userId + " AND articleId = " + articleId);
            if (this.rs.next()) {
                present = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return present;
    }

    public boolean checkActif(int userId, int articleId){
        boolean actif = false;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM achat WHERE utilisateurId = " + userId + " AND articleId = " + articleId);
            if (this.rs.next()) {
                boolean statut = this.rs.getBoolean("actif");
                if(statut){
                    actif = true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return actif;
    }

    public void changeActivation(int userId, int articleId){
        if(this.checkActif(userId, articleId)){
            try {
                String sql = "UPDATE achat SET actif = ? WHERE utilisateurId = ? AND articleId = ? ";
                PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

                pstmt.setBoolean(1, false);
                pstmt.setInt(2, userId);
                pstmt.setInt(3, articleId);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }else{
            try {
                String sql = "UPDATE achat SET actif = ? WHERE utilisateurId = ? AND articleId = ? ";
                PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

                pstmt.setBoolean(1, true);
                pstmt.setInt(2, userId);
                pstmt.setInt(3, articleId);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
