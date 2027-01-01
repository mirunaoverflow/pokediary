package com.example.pokediary;

import DAO.utilisateurDAO;
import Metier.SessionUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import DAO.histoTacheDAO;
import DAO.journalDAO;
import Metier.HistoTache;
import Metier.Journal;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.stream.Collectors;

public class OldEntriesControl implements Initializable {
    // Initialisation des variables
    @FXML public ListView<HistoTache> histoTasklist;
    @FXML public ListView<Journal> diaryList;
    @FXML public TextArea entryDiary;
    @FXML public Text notask;
    @FXML public Text hiddentext;
    @FXML public ImageView feeling;
    @FXML public Text dateDiary;

    private final histoTacheDAO histodao = new histoTacheDAO();
    public Text comment;
    private final journalDAO j = new journalDAO();


    public void initialize(URL url, ResourceBundle resourceBundle) {
        int userId = SessionUtil.getUserId();
        try {
            loadDiary();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        utilisateurDAO dao = new utilisateurDAO();

        diaryList.setOnMouseClicked(e -> {
            /* Lorsqu'on clique sur une des anciennes entrées de journal on supprime les informations précédentes
            des cases et on les rempli avec les informations de l'entrée de journal selectionnée.
            */
            hiddentext.setText("");
            entryDiary.clear();
            notask.setText("");
            Journal selected = diaryList.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            String dateD = String.valueOf(selected.getDateJournal());
            dateDiary.setText(dateD);
            String entryJ = String.valueOf(selected.getEntree());
            entryDiary.setWrapText(true);
            entryDiary.setMaxWidth(800);
            entryDiary.appendText(entryJ);
            Date dateJournal = selected.getDateJournal();
            histoTasklist.getItems().setAll(histodao.readByDay(dateJournal,userId));

            String path = switch (selected.getEmotionId()) {
                case 1 -> "/img/angry.png";
                case 2 -> "/img/annoyed.png";
                case 3 -> "/img/happy.png";
                case 4 -> "/img/sad.png";
                case 5 -> "/img/weird.png";
                default -> null;
            };

            String com = switch (selected.getEmotionId()) {
                case 1 -> "PRIMEAPE is also always furious >:0 ";
                case 2 -> "One of those days huh?";
                case 3 -> "You had a BLISSEY day :D ";
                case 4 -> "Some days are like WHISMUR :(";
                case 5 -> "Well at least KLEFKI didn't steal your keys.. ";
                default -> null;
            };
            if (com != null){
                comment.setText(com);
            }


            if (path != null) {
                feeling.setImage(new Image(getClass().getResourceAsStream(path)));
            }
            if (histoTasklist.getItems().isEmpty()){
                notask.setText("No tasks done on this date but you've got this!");
            }

        });

    }

    public void loadDiary() throws SQLException {
        int userId = SessionUtil.getUserId();
        Date today = Date.valueOf(LocalDate.now());

        diaryList.getItems().setAll(
                j.read(userId).stream()
                        .filter(entry -> entry.getDateJournal() != null && !entry.getDateJournal().equals(today))
                        .sorted(Comparator.comparing(Journal::getDateJournal).reversed())
                        .collect(Collectors.toList())
        );
    }


    // Navigation entre pages + restrictions
    @FXML
    private void cantUseThat(ActionEvent event) throws IOException {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("You can't use that.");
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

}
