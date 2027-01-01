package DAO;
import Metier.Citation;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class citationDAO  extends DAO<Citation> {
    private ResultSet rs;
    @Override
    public Citation create(Citation obj) {
        return obj;
    }


    @Override
    public Citation update(Citation obj) {
        return obj;
    }


    @Override
    public void delete(Citation obj) {
        return;
    }


    public ArrayList<Citation> read() {
        ArrayList<Citation> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM citation";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Citation p = new Citation(
                        rs.getInt("citationId"),
                        rs.getString("citationtxt")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    public Citation getRandomCitation() {
        Citation c = null;
        try {
            String sql = "SELECT citationId, citationtxt FROM citation ORDER BY RAND() LIMIT 1";
            this.rs = this.stmt.executeQuery(sql);
            if (this.rs.next()) {
                c = new Citation(rs.getInt("citationId"), rs.getString("citationtxt"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }
    public Citation read(int id) {
        Citation p = null;
        try {
            String sql = "SELECT * FROM citation WHERE citationId = ?";
            this.rs = this.stmt.executeQuery(sql);

            try (PreparedStatement ps = connect.prepareStatement(sql)) {
                ps.setInt(1, id);
            }
            if (this.rs.next()) {
                p = new Citation(
                        rs.getInt("citationId"),
                        rs.getString("citationtxt")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}
