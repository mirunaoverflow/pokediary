package com.example.pokediary;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import DAO.achatDAO;
import DAO.inventaireDAO;
import DAO.utilisateurDAO;
import Metier.Achat;
import Metier.Inventaire;
import Metier.SessionUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ShopControl implements Initializable {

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
    private void buyEgg(ActionEvent event) throws IOException { //Partie achat d'oeuf
        Node node = (Node) event.getSource() ;
        String data = (String) node.getUserData();
        int oeufId = Integer.parseInt(data); //On récupère la userdata du bouton utlisé, correspondant à l'id de l'oeuf


        inventaireDAO daoInventaire = new inventaireDAO();
        utilisateurDAO daoUtilisateur = new utilisateurDAO();

        int nbPointsUser = daoUtilisateur.getNbPointsByUserId(SessionUtil.getUserId());

        if(daoInventaire.pokePresent(SessionUtil.getUserId(), oeufId)) { //Si on possède déjà l'oeuf, on ne permet pas l'achat
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You already have this egg !");
            alert.showAndWait();
        }else if(nbPointsUser < 90) { //Si on a pas assez de points pour acheter, erreur
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You need at least 90 points to buy an egg !");
            alert.showAndWait();
        }else{
            daoInventaire.create(
                    new Inventaire(oeufId, SessionUtil.getUserId(), 0)
            ); //On rajoute l'oeuf dans l'inventaire
            daoUtilisateur.setPokemonAfficheIdNouv(SessionUtil.getUserId(), oeufId); //Et on le place en tant que poké actif
            daoUtilisateur.setNbPointsNouv(SessionUtil.getUserId(), (daoUtilisateur.getNbPointsByUserId(SessionUtil.getUserId())-90));

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You bought a new egg !");
            alert.showAndWait();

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
    }

    @FXML
    private void buyAccessory(ActionEvent event) throws IOException {
        Node node = (Node) event.getSource() ;
        String data = (String) node.getUserData();
        int articleId = Integer.parseInt(data); //On récupère la userdata du bouton utlisé, correspondant à l'id de l'article

        utilisateurDAO daoUtilisateur = new utilisateurDAO();
        achatDAO daoAchat = new achatDAO();


        int nbPointsUser = daoUtilisateur.getNbPointsByUserId(SessionUtil.getUserId());


        if(daoAchat.articlePresent(SessionUtil.getUserId(), articleId)) { //Si on possède déjà l'article, on ne permet pas l'achat
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You already have this accessory !");
            alert.showAndWait();
        }else if(nbPointsUser < 180) { //Si on a pas assez de points pour acheter, erreur
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You need at least 180 points to buy an accessory !");
            alert.showAndWait();
        }else{
            daoAchat.create(
                    new Achat(SessionUtil.getUserId(), articleId, true)
            ); //On rajoute l'accessoire dans la table achat
            daoUtilisateur.setNbPointsNouv(SessionUtil.getUserId(), (daoUtilisateur.getNbPointsByUserId(SessionUtil.getUserId())-180));

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("You bought a new accessory !");
            alert.showAndWait();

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
    }
}

