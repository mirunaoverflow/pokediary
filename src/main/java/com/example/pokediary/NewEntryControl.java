package com.example.pokediary;
import DAO.histoTacheDAO;
import DAO.journalDAO;
import Metier.HistoTache;
import Metier.Journal;
import Metier.SessionUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class NewEntryControl implements Initializable {
// Initialisation des variables
    @FXML public ListView<HistoTache> histoTasklist;
    @FXML public TextArea journalEntry;
    @FXML private RadioButton sad;
    @FXML private RadioButton happy;
    @FXML private RadioButton weird;
    @FXML private RadioButton angry;
    @FXML private RadioButton annoyed;
    @FXML public Text shownDate;

    private final histoTacheDAO histodao = new histoTacheDAO();
    private final Date currentDate = Date.valueOf(LocalDate.now());
    private final journalDAO journalDao = new journalDAO();
    private Integer todayJournalId = null;


    // partie initialisation de la session sur cette page
    public void initialize(URL url, ResourceBundle resourceBundle) {

        int userId = SessionUtil.getUserId();
        shownDate.setText(String.valueOf(currentDate));
        loadTasks();
        Journal existing = journalDao.findTodayByUserId(userId);
        journalEntry.setWrapText(true);
        journalEntry.setMaxWidth(1000);
        if (existing != null) {
            todayJournalId = existing.getJournalId();
            journalEntry.setText(existing.getEntree());
            selectEmotion(existing.getEmotionId());
        } else {
            journalEntry.clear();
            clearEmotionSelection();
        }
    }

//partie Journal
    @FXML
    private void saveJournalEntry(ActionEvent event) throws IOException {
        /* Cette fonction est declenchée lorsqu'on clique sur le bouton 'Submit entry'.
        Elle sert à sauvegarder notre entrée de journal. */

        int userId = SessionUtil.getUserId();
        if (userId == -1) return; //mesure de sécurité car c'est impossible que l'utilisateur ait pour ID -1

        String entry = journalEntry.getText(); //on sauvegarde le texte retrouvé dans le textearea dans la variable entry
        if (entry == null) entry = "";

        int emotionId = getSelectedEmotionId();
        Journal j = new Journal();
        j.setUtilisateurId(userId);
        j.setEmotionId(emotionId);
        j.setEntree(entry);

        if (todayJournalId == null) {
            // si l'entrée de journal n'existe pas on en crée une
            journalDao.create(j);

            // Reload to get today's journalId and keep future edits as UPDATE
            Journal reloaded = journalDao.findTodayByUserId(userId);
            if (reloaded != null) todayJournalId = reloaded.getJournalId();

        } else {
            //si l'entrée de journal existe déjà alors on l'a met à jour
            j.setJournalId(todayJournalId);
            journalDao.update(j);
        }


    }

    //partie Emotion
    private int getSelectedEmotionId() {
        /* Cette fonction retourne l'ID selon l'emotion qui a été choisi parmi les boutons radio */

        if (angry.isSelected()) return 1;
        if (annoyed.isSelected()) return 2;
        if (happy.isSelected()) return 3;
        if (sad.isSelected()) return 4;
        if (weird.isSelected()) return 5;
        return 0;
    }

    private void clearEmotionSelection() {
        angry.setSelected(false);
        annoyed.setSelected(false);
        happy.setSelected(false);
        sad.setSelected(false);
        weird.setSelected(false);
    }

    private void selectEmotion(int emotionId) {
        clearEmotionSelection();
        switch (emotionId) {
            case 1 -> angry.setSelected(true);
            case 2 -> annoyed.setSelected(true);
            case 3 -> happy.setSelected(true);
            case 4 -> sad.setSelected(true);
            case 5 -> weird.setSelected(true);
        }
    }

    private void loadTasks() {
        int userId = SessionUtil.getUserId();
        histoTasklist.getItems().setAll(histodao.readByDay(currentDate,userId));
    }



    // Navigation entre pages + restrictions

    @FXML
    private void openHomepage(ActionEvent event) throws IOException {
        saveJournalEntry(null);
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
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You can't use that.");
        alert.showAndWait();
    }
}
