package DAO;

import Metier.Emotion;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class emotionDAO extends DAO<Emotion>{
    private ResultSet rs;


    @Override
    public Emotion create(Emotion obj) {
        return obj;
    }


    @Override
    public Emotion update(Emotion obj) {
        return obj;
    }


    @Override
    public void delete(Emotion obj) {
        return;
    }


    public ArrayList<Emotion> read() {
        ArrayList<Emotion> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM emotion";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Emotion p = new Emotion(
                        rs.getInt("emotionId"),
                        rs.getString("nomEmotion"),
                        rs.getString("cheminSpriteEmo")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public Emotion read(int id) {
        Emotion p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM emotion WHERE emotionId = " + id);

            if (this.rs.next()) {
                p = new Emotion(
                        rs.getInt("emotionId"),
                        rs.getString("nomEmotion"),
                        rs.getString("cheminSpriteEmo")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}
