package DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Metier.Oeuf;

public class oeufDAO extends DAO<Oeuf> {

    private ResultSet rs;


    @Override
    public Oeuf create(Oeuf obj) {
        return obj;
    }


    @Override
    public Oeuf update(Oeuf obj) {
        return obj;
    }


    @Override
    public void delete(Oeuf obj) {
        return;
    }



    public ArrayList<Oeuf> read() {
        ArrayList<Oeuf> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM oeuf";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Oeuf p = new Oeuf(
                        rs.getInt("oeufId"),
                        rs.getInt("bonheurRequis"),
                        rs.getInt("articleId"),
                        rs.getInt("pokemonId")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }



    public Oeuf read(int id) {
        Oeuf p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM oeuf WHERE oeufId = " + id);

            if (this.rs.next()) {
                p = new Oeuf(
                        rs.getInt("oeufId"),
                        rs.getInt("bonheurRequis"),
                        rs.getInt("articleId"),
                        rs.getInt("pokemonId")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}