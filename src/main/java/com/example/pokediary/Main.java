package com.example.pokediary;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/Connection.fxml")
        );

        Scene scene = new Scene(loader.load());
        Image icon = new Image(getClass().getResourceAsStream("/img/heart.png"));
        stage.getIcons().add(icon);
        stage.setResizable(false);
        stage.setTitle("Pokediary");
        stage.setScene(scene);
        stage.show();
    }
}
