package com.example.pokediary;
import DAO.*;
import Metier.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.concurrent.atomic.AtomicInteger;

import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class HomepageControl implements Initializable {
    @FXML private Text nbPoints;
    @FXML private TextField descriptionField;
    @FXML private ListView<Tache> taskList;
    @FXML private ComboBox difficulty;
    @FXML private ImageView ivPokeSprite;
    @FXML private Text barreBonheur;
    @FXML private Text quot;
    @FXML private ImageView halo;
    @FXML private ImageView sparkles;
    @FXML private ImageView heart;
    private final utilisateurDAO userDao = new utilisateurDAO();
    private final tacheDAO taskDao = new tacheDAO();
    private final citationDAO citationDao = new citationDAO();
    private int pokeAfficheId;
    private int bonheur;
    private int points;


    // partie initialisation de la session sur cette page
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        int userId = SessionUtil.getUserId();

        utilisateurDAO dao = new utilisateurDAO();
        inventaireDAO daoInventaire = new inventaireDAO();

        this.points = dao.getNbPointsByUserId(userId);
        nbPoints.setText("Total points : " + this.points);
        loadTasks();
        difficulty.getItems().setAll("Easy", "Medium", "Hard");
        difficulty.setValue("Easy"); //valeur par defaut


        Citation c = citationDao.getRandomCitation();
        quot.setText(String.valueOf(c));
        pokeAfficheId = dao.getPokemonAfficheIdByUserId(userId);
        bonheur = daoInventaire.getBonheur(userId, pokeAfficheId);

        loadPoke();
        loadBar();

        //Lorsqu'on clique sur une tache elle est considerée comme finie et on gagne des points
        taskList.setOnMouseClicked(e -> {
            Tache selected = taskList.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            int newuserpoints = this.points + selected.getPoints();
            dao.setNbPointsNouv(userId, newuserpoints); //On met à jour le nombre de points de l'utilisateur
            int newpokebonheur = bonheur + selected.getPoints();
            daoInventaire.setBonheurNouv(userId, pokeAfficheId, newpokebonheur); //et le bonheur du pokémon actuellement affiché

            // Mise à jour des points affichés
            this.points = newuserpoints;
            bonheur = newpokebonheur;
            nbPoints.setText("Total points : " + newuserpoints);
            taskDao.delete(selected);
            loadTasks(); //on reload les tâches
            checkEvolution(userId); //et on vérifie s'il y a eu une évolution puisque le bonheur a augmenté
        });
    }
    // partie Evolution pokemon
    private void checkEvolution(int userId) {
        pokemonDAO daoPokemon = new pokemonDAO();
        inventaireDAO daoInventaire = new inventaireDAO();

        int bonheurMax = daoPokemon.getBonheurMax(pokeAfficheId);
        int evolutionId = daoPokemon.getEvolutionId(pokeAfficheId);

        if(bonheur >= bonheurMax && evolutionId > 0 && !daoInventaire.pokePresent(userId, evolutionId)) {  //On vérifie si le bonheur dépasse le seuil requis, si le pokémon a bien une évolution et si l'évolution n'est pas déjà présente dans l'inventaire
            daoInventaire.create(
                    new Inventaire(evolutionId, userId, 0)
            );
            userDao.setPokemonAfficheIdNouv(userId, evolutionId);
            this.pokeAfficheId = evolutionId;
            this.bonheur = 0;
            loadPoke();
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("Your pokemon evolved !!!");
            alert.showAndWait();
        }
        loadBar();
    }

    private void loadBar() {   //Pour mettre à jour la barre de bonheur quand nécessaire
        pokemonDAO daoPokemon = new pokemonDAO();
        int bonheurMax = daoPokemon.getBonheurMax(pokeAfficheId);
        barreBonheur.setText(bonheur + " / " + bonheurMax);
    }

    private void loadPoke(){   //Charge le sprite du pokemon, sert à refresh l'affichage
        int userId = SessionUtil.getUserId();
        pokemonDAO daoPokemon = new pokemonDAO();

        achatDAO daoAchat = new achatDAO();

        String cheminSpritePoke = daoPokemon.getCheminById(pokeAfficheId);
        Image pokeSprite = new Image(getClass().getResource(cheminSpritePoke).toString());
        ivPokeSprite.setImage(pokeSprite);

        if(daoAchat.checkActif(userId, 1)){
            sparkles.setVisible(true);
        }else{
            sparkles.setVisible(false);
        }
        if(daoAchat.checkActif(userId, 2)){
            heart.setVisible(true);
        }else{
            heart.setVisible(false);
        }
        if(daoAchat.checkActif(userId, 3)){
            halo.setVisible(true);
        }else{
            halo.setVisible(false);
        }
    }


    // La TO-DO List

    private void loadTasks() {
        int userId = SessionUtil.getUserId();
        taskList.getItems().setAll(taskDao.read(userId));
    }

    @FXML
    private void addTask() {
        int userId = SessionUtil.getUserId();
        String desc = descriptionField.getText();
        String diff = difficulty.getValue().toString(); // to string optionnel mais optimal
        int pointsTask = pointsForTask(diff);

        if (userId == -1 || desc == null || desc.isBlank()) return;

        taskDao.create(new Tache(
                0,
                Date.valueOf(LocalDate.now()),
                pointsTask,
                userId,
                desc
        ));
        descriptionField.clear();
        loadTasks();
    }

    private int pointsForTask(String diff) {
        int pointstache;
        if (diff == "Easy") {
            pointstache = 5;
        } else if (diff == "Medium") {
            pointstache = 10;
        } else {
            pointstache = 15;
        }
        return pointstache;
    }

    // Navigation entre pages + restrictions
    @FXML
    private void openNewEntry(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/NewEntry.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void openOldEntries(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/OldEntries.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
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
    private void cantUseThat(ActionEvent event) throws IOException {

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("New features coming soon !");
        alert.showAndWait();
    }

    @FXML
    private void cantUseThat2(ActionEvent event) throws IOException {

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You can't use that.");
        alert.showAndWait();
    }

    @FXML
    private void cantClose(ActionEvent event) throws IOException {

        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You can't close that.");
        alert.showAndWait();
    }

    @FXML
    private void openInventory(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/Inventory.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}

