package DAO;

import Metier.Article;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class articleDAO extends DAO<Article> {
    private ResultSet rs;


    @Override
    public Article create(Article obj) {
        return obj;
    }


    @Override
    public Article update(Article obj) {
        return obj;
    }


    @Override
    public void delete(Article obj) {
        return;
    }


    public ArrayList<Article> read() {
        ArrayList<Article> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM article";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Article p = new Article(
                        rs.getInt("articleId"),
                        rs.getString("nomArticle"),
                        rs.getString("cheminSpriteArt")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public Article read(int id) {
        Article p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM article WHERE articleId = " + id);

            if (this.rs.next()) {
                p = new Article(
                        rs.getInt("articleId"),
                        rs.getString("nomArticle"),
                        rs.getString("cheminSpriteArt")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}
