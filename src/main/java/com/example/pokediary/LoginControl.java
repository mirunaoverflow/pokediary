package com.example.pokediary;

import DAO.utilisateurDAO;
import Metier.Utilisateur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import Metier.SessionUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class LoginControl {
    private static int currentUserId;
    @FXML
    private TextField txtUsernameLogin;

    @FXML
    private PasswordField txtPasswordLogin;

    @FXML
    private AnchorPane rootPane;
        @FXML
        private void openConnectionPage(ActionEvent event) throws IOException {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/fxml/Connection.fxml")
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    @FXML
    private void Login() throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        String username = txtUsernameLogin.getText();
        String password = txtPasswordLogin.getText();

        byte[] encodedhash = digest.digest(
                password.getBytes(StandardCharsets.UTF_8));   //On hash le mdp en la variable digest créé avant (donc avec le hash SHA-256)

        utilisateurDAO dao = new utilisateurDAO();
        Utilisateur user = dao.findByNomCompte(username);

        if (user == null) {   //Erreur s'il n'y a pas de nom d'utilisateur
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("User not found.");
            alert.setContentText("The username is incorrect.");
            alert.showAndWait();

            return;
        }

        if (!Base64.getEncoder().encodeToString(encodedhash).equals(user.getMdp())) {  //Erreur si le mdp hashé n'est pas égal au mdp hashé stocké dans la bdd
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Incorrect password.");
            alert.setContentText("The password entered is incorrect.");
            alert.showAndWait();
            return;
        }

/**
        if (!user.getMdp().equals(password)) {   //mdp "haha" hash si jamais : CQsjXp648Zfy3ZJ5NyIsVwOW2XEiLZAJqRieK2zAosE=
            System.out.println("Wrong password");
            return;
        }
 **/
        SessionUtil.setUserId(user.getUtilisateurId());

        openHomepage();
    }

    @FXML
    private void openHomepage() throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/Homepage.fxml")
        );

        Stage stage = (Stage) rootPane.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
        stage.show();
    }

    @FXML
    private void needLogin(ActionEvent event) throws IOException {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You need to be logged in to use that.");
        alert.showAndWait();
    }


}
