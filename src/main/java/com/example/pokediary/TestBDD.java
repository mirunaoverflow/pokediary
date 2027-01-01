package com.example.pokediary;

import bdd.DatabaseConnection;
import javafx.application.Application;
import javafx.stage.Stage;

import java.sql.Connection;

public class TestBDD extends Application {
// test pour verifier si on se connecte à la bdd
    @Override
    public void start(Stage stage) throws Exception {
        try {
            Connection conn = DatabaseConnection.getConnection();
            System.out.println("Connected to pokediary");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}