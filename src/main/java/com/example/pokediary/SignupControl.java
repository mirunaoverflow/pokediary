package com.example.pokediary;

import DAO.inventaireDAO;
import DAO.utilisateurDAO;
import Metier.Inventaire;
import Metier.SessionUtil;
import Metier.Utilisateur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.regex.Pattern;

public class SignupControl {

    @FXML
    private TextField txtUsernameSignup;

    @FXML
    private PasswordField txtPasswordSignup;

    @FXML
    private Button SignupBTN;

    @FXML
    private AnchorPane rootPane;

    @FXML
    private void openConnectionPage(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/Connection.fxml"));

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void Signup() throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256"); //type de hash utilisé

        String username = txtUsernameSignup.getText();
        String password = txtPasswordSignup.getText();

        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) { //Si pas d'username, ou pas de mdp, erreur
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("All fields are required.");
            alert.setContentText("You must enter a username and a password.");
            alert.showAndWait();
            return;
        }

        utilisateurDAO dao = new utilisateurDAO();

        if (dao.findByNomCompte(username) != null) {  //Si le nom d'utilisateur est déjà pris
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Username already exists.");
            alert.setContentText("You must choose a different username.");
            alert.showAndWait();
            return;
        }

        if(!Pattern.matches("^.{8,}$", password)) {  //le mdp doit faire au moins 8 caractères
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Password format is incorrect.");
            alert.setContentText("A password must contain at least 8 characters.");
            alert.showAndWait();
            return;
        }

        if(!Pattern.matches(".*[a-z].*", password)){ //le mdp doit avoir une minuscule
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Password format is incorrect.");
            alert.setContentText("A password must contain at least one lowercase letter.");
            alert.showAndWait();
            return;
        }

        if(!Pattern.matches("^.*[A-Z].*$", password)){ //et aussi une majuscule
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Password format is incorrect.");
            alert.setContentText("A password must contain at least one uppercase letter.");
            alert.showAndWait();
            return;
        }

        if(!Pattern.matches("^.*[0-9].*$", password)){ //et aussi un nombre
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Password format is incorrect.");
            alert.setContentText("A password must contain at least one digit.");
            alert.showAndWait();
            return;
        }

        if(!Pattern.matches("^.*[@#$%^&+=!?].*$", password)){ // et enfin un caractère spécial (@ ou # ou $ ou % ou ^ ou & ou + ou = ou ! ou ?
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Password format is incorrect.");
            alert.setContentText("A password must contain at least one special character.");
            alert.showAndWait();
            return;
        }

        if(!Pattern.matches("^.*(\\S+$).*$", password)){ //pas d'espace dans le mot de passe
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Password format is incorrect.");
            alert.setContentText("A password cannot contain any spaces.");
            alert.showAndWait();
            return;
        }

        byte[] encodedhash = digest.digest(
                password.getBytes(StandardCharsets.UTF_8));

        String passwordHash = Base64.getEncoder().encodeToString(encodedhash);

        Utilisateur u = new Utilisateur(0, username, 0, passwordHash, 20);  //si les tests sont passés, on crée l'utlisateur correspondant

        inventaireDAO daoInventaire = new inventaireDAO();

        dao.create(u);

        utilisateurDAO newDao = new utilisateurDAO();
        int newId = (newDao.findByNomCompte(username)).getUtilisateurId();
        daoInventaire.create(
                new Inventaire(20, newId, 0)
        ); //et on ajoute dans son inventaire un oeuf de Litten (décidé arbitrairement, il faut bien un pokémon pour commencer)

        System.out.println("Success: Account created successfully");
        SessionUtil.setUserId(newId);
        openHomepage();
    }

    @FXML
    private void openHomepage() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/Homepage.fxml"));

        Stage stage = (Stage) rootPane.getScene().getWindow();
        stage.setScene(new Scene(root));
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
