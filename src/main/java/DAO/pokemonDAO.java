package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Metier.Pokemon;

public class pokemonDAO extends DAO<Pokemon> {

    private ResultSet rs;


    @Override
    public Pokemon create(Pokemon obj) {
        return obj;
    }


    @Override
    public Pokemon update(Pokemon obj) {
        return obj;
    }


    @Override
    public void delete(Pokemon obj) {
        return;
    }


    public ArrayList<Pokemon> read() {
        ArrayList<Pokemon> liste = new ArrayList<>();

        try {
            String sql = "SELECT * FROM pokemon";
            this.rs = this.stmt.executeQuery(sql);

            while (this.rs.next()) {
                Pokemon p = new Pokemon(
                        this.rs.getInt("pokemonId"),
                        this.rs.getString("nom"),
                        this.rs.getInt("bonheurMax"),
                        this.rs.getString("cheminSpritePoke"),
                        this.rs.getInt("evolutionId")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }


    public Pokemon read(int id) {
        Pokemon p = null;
        try {
            this.rs = this.stmt.executeQuery("SELECT * FROM pokemon WHERE pokemonId = " + id);

            if (this.rs.next()) {
                p = new Pokemon(
                        rs.getInt("pokemonId"),
                        rs.getString("nom"),
                        rs.getInt("bonheurMax"),
                        rs.getString("cheminSpritePoke"),
                        rs.getInt("evolutionId")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    public String getCheminById(int id) {
        String cheminSpritePoke = "";
        try {
            this.rs = this.stmt.executeQuery("SELECT cheminSpritePoke FROM pokemon WHERE pokemonId = " + id);

            if(this.rs.next()){
                cheminSpritePoke = rs.getString("cheminSpritePoke");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cheminSpritePoke;
    }

    public int getBonheurMax(int id){
        int bonheurMax = 0;
        try {
            this.rs = this.stmt.executeQuery("SELECT bonheurMax FROM pokemon WHERE pokemonId = " + id);

            if(this.rs.next()){
                bonheurMax = rs.getInt("bonheurMax");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bonheurMax;
    }

    public int getEvolutionId(int id){
        int evolutionId = 0;
        try {
            this.rs = this.stmt.executeQuery("SELECT evolutionId FROM pokemon WHERE pokemonId = " + id);

            if(this.rs.next()){
                evolutionId = rs.getInt("evolutionId");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return evolutionId;
    }
}