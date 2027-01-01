package DAO;

import Metier.Journal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class journalDAO extends DAO<Journal> {
    private ResultSet rs;


    @Override
    public Journal create(Journal obj) {
        try {
            String sql = "INSERT INTO journal (utilisateurId, emotionId, dateJournal, entree) VALUES (?, ?, ?, ?)";

            PreparedStatement pstmt = connect.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, obj.getUtilisateurId());
            pstmt.setInt(2, obj.getEmotionId());
            pstmt.setDate(3, obj.getDateJournal());
            pstmt.setString(4, obj.getEntree());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }

    @Override
    public Journal update(Journal obj) {
        String sql = "UPDATE journal SET emotionId = ?, entree = ? WHERE journalId = ?";

        try (PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setInt(1, obj.getEmotionId());
            ps.setString(2, obj.getEntree());
            ps.setInt(3, obj.getJournalId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return obj;
    }
    public Journal findTodayByUserId(int userId) {
        String sql = """
            SELECT * FROM journal
            WHERE utilisateurId = ? AND dateJournal = CURDATE()
            ORDER BY journalId DESC
            LIMIT 1
        """;

        try (PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Journal j = new Journal();
                    j.setJournalId(rs.getInt("journalId"));
                    j.setUtilisateurId(rs.getInt("utilisateurId"));
                    j.setEmotionId(rs.getInt("emotionId"));
                    j.setDateJournal(rs.getDate("dateJournal"));
                    j.setEntree(rs.getString("entree"));
                    return j;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void delete(Journal obj) {
        return;
    }


    public ArrayList<Journal> read() {
        ArrayList<Journal> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM journal";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Journal p = new Journal(
                        this.rs.getInt("journalId"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getInt("emotionId"),
                        this.rs.getDate("dateJournal"),
                        this.rs.getString("entree")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public ArrayList<Journal> read(int utilisateurId) {
        ArrayList<Journal> liste = new ArrayList<>();
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM journal WHERE utilisateurId = " + utilisateurId +" ORDER BY dateJournal DESC");

            while (rs.next()) {
                Journal p = new Journal(
                        this.rs.getInt("journalId"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getInt("emotionId"),
                        this.rs.getDate("dateJournal"),
                        this.rs.getString("entree")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }


    public Journal readJournal(int journalId) {
        Journal p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM journal WHERE journalId = " + journalId);

            if (this.rs.next()) {
                p = new Journal(
                        this.rs.getInt("journalId"),
                        this.rs.getInt("utilisateurId"),
                        this.rs.getInt("emotionId"),
                        this.rs.getDate("dateJournal"),
                        this.rs.getString("entree")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}
