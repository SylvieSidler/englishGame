package englishProject.Controllers;

import englishProject.Jeu;
import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DialogController {

    @FXML
    Label themeLabel;
    @FXML
    ChoiceBox<String> theme;
    @FXML
    Label zoneLabel;
    @FXML
    ChoiceBox<String> zoneBox;
    @FXML
    Label nbQuestionsLabel;
    @FXML
    ChoiceBox<Integer> nbQuestion;

    @FXML private ComboBox<String> zoneComboBox;
    @FXML private ComboBox<String> themeComboBox;
    @FXML private Button cancelButton;
    @FXML private Button confirmButton;
    // Instance unique pour le Singleton
    private static MainController instance;

    @FXML
    public void initialize() {
        // Initialisation des valeurs dans les ComboBox
        java.util.List<String> zones = QuestionDAO.getAllZones();
        zones.addFirst("All");
        List<String> themes = QuestionDAO.getAllThemes();
        themes.addFirst("All");
        zoneComboBox.getItems().addAll(zones);
        themeComboBox.getItems().addAll(themes);
    }

    /*public void initialize(){
        themeLabel.setText("Theme");
        ArrayList<String> themes = QuestionDAO.getAllThemes();
        for (String them : themes){
            theme.getItems().add(them);
        }
        zoneLabel.setText("Zone");
        ArrayList<String> zones = QuestionDAO.getAllZones();
        for (String zone : zones){
            zoneBox.getItems().add(zone);
        }
        zoneLabel.setText("Number of questions");
        int nb = bib.getNbQuestions();
        for (int i=1; i<=nb; i++){
            nbQuestion.getItems().add(i);
        }
    }*/


    public String getResultTheme(){
        String res = theme.getValue();
        if (res.isEmpty()){
            showAlert("Choice Box left empty", "A choice from the Choice Box should be selected");
        }
        return res;
    }

    public String getResultZone(){
        String res = zoneBox.getValue();
        if (res.isEmpty()){
            showAlert("Choice Box left empty", "A choice from the Choice Box should be selected");
        }
        return res;
    }

    public int getResultNbQuestion(){
        int res = nbQuestion.getValue();
        if (res == 0){
            showAlert("Choice Box left empty", "A choice from the Choice Box should be selected");
        }
        return res;
    }

    public static void showAlert(String title, String message){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML public void cancel() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
    @FXML public void createNewGame() {
        Stage stage = Jeu.getInstance().getStage();
        MainController.getInstance().openQuiz(stage);
        stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }



}
