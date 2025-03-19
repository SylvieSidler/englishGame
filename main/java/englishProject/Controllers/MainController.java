package englishProject.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.ListView;

public class MainController {

    @FXML private ComboBox<String> zoneComboBox;
    @FXML private ComboBox<String> themeComboBox;
    @FXML private Spinner<Integer> questionSpinner;
    @FXML private Button startButton;
    @FXML private Button courseButton;

    @FXML
    public void initialize() {
        // Initialisation des valeurs dans les ComboBox
        zoneComboBox.getItems().addAll("GB", "USA", "Australie", "Irlande", "Canada", "Nouvelle-Zélande");
        themeComboBox.getItems().addAll("monuments", "lieux", "événements", "animaux", "états/régions", "fleuves", "vêtements traditionnels");
    }

    @FXML
    public void startQuiz() {
        // Logique pour démarrer le quiz
    }

    @FXML
    public void openCourse() {
        // Logique pour afficher la section cours
    }

}
