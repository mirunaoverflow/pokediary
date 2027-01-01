package com.example.pokediary;
import DAO.achatDAO;
import DAO.inventaireDAO;
import DAO.tacheDAO;
import DAO.utilisateurDAO;
import Metier.SessionUtil;
import Metier.Tache;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;


public class InventoryControl implements Initializable {

    @FXML
    private Text nbpoints;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        int userId = SessionUtil.getUserId();

        utilisateurDAO dao = new utilisateurDAO();
        int points = dao.getNbPointsByUserId(userId);
        nbpoints.setText("You have " + points + " points !");
    }

    @FXML
    private void openHomepage(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/Homepage.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void cantClose(ActionEvent event) throws IOException {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You can't close that.");
        alert.showAndWait();
    }
    @FXML
    private void cantUseThat(ActionEvent event) throws IOException {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You can't use that.");
        alert.showAndWait();
    }

    @FXML
    private void cantUseThat2(ActionEvent event) throws IOException {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("New features coming soon !");
        alert.showAndWait();
    }

    @FXML
    private void openShop(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/Shop.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void changePoke(ActionEvent event) throws IOException {
        Node node = (Node) event.getSource() ;
        String data = (String) node.getUserData();
        int pokeId = Integer.parseInt(data);  //On récupère la userdata du bouton qui a été utilisé, correspondant à l'id du pokémon

        inventaireDAO daoInventaire = new inventaireDAO();
        utilisateurDAO daoUtilisateur = new utilisateurDAO();

        if(daoInventaire.pokePresent(SessionUtil.getUserId(), pokeId)) { //Si on possède bel et bien le pokémon alors on le change et on retourne sur l'accueil
            daoUtilisateur.setPokemonAfficheIdNouv(SessionUtil.getUserId(),  pokeId);

            Parent root = FXMLLoader.load(
                    getClass().getResource("/fxml/Homepage.fxml")
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        }else{ //Sinon erreur car on a pas le pokémon
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You don't have this pokemon yet !");
            alert.showAndWait();
        }
    }

    @FXML
    private void changeAccessory(ActionEvent event) throws IOException {
        Node node = (Node) event.getSource() ;
        String data = (String) node.getUserData();
        int accessoryId = Integer.parseInt(data);  //On récupère la userdata du bouton qui a été utilisé, correspondant à l'id de l'accessoire

        achatDAO daoAchat = new achatDAO();

        if(daoAchat.articlePresent(SessionUtil.getUserId(), accessoryId)) { //Si on possède bel et bien l'accessoire alors on change son état
            daoAchat.changeActivation(SessionUtil.getUserId(), accessoryId);

            Parent root = FXMLLoader.load(
                    getClass().getResource("/fxml/Homepage.fxml")
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        }else{ //Sinon erreur car on a pas l'accessoire
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You don't have this accessory yet !");
            alert.showAndWait();
        }
    }
}