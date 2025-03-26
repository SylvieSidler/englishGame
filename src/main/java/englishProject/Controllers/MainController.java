package englishProject.Controllers;

import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import englishProject.Jeu;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Parent;

import java.io.IOException;
import java.util.List;

public class MainController {

    @FXML private ComboBox<String> zoneComboBox;
    @FXML private ComboBox<String> themeComboBox;
    @FXML private Button startButton;
    @FXML private Button courseButton;
    private Jeu jeu;

    @FXML
    public void initialize() {
        jeu = new Jeu();

        // Initialisation des valeurs dans les ComboBox
        List<String> zones = QuestionDAO.getAllZones();
        zones.addFirst("All");
        List<String> themes = QuestionDAO.getAllThemes();
        themes.addFirst("All");
        zoneComboBox.getItems().addAll(zones);
        themeComboBox.getItems().addAll(themes);
    }

    @FXML
    public void startQuiz() {
        // Vérifie que l'utilisateur a bien sélectionné une zone et un thème
        String selectedZone = zoneComboBox.getValue();
        String selectedTheme = themeComboBox.getValue();

        if (selectedZone == null || selectedTheme == null) {
            System.out.println("Please select a geographical zone and a theme.");
        }

        jeu.newJeu(selectedZone, selectedTheme);

        // Charger l'interface du quiz
        try {
            BorderPane root = new BorderPane();

            FXMLLoader loaderGame = new FXMLLoader(getClass().getResource("/views/game-view.fxml"));
            Parent game = loaderGame.load();
            // Passer l'instance du jeu au contrôleur du quiz
            GameController gameController = loaderGame.getController();
            gameController.setJeu(jeu);

            FXMLLoader loaderMenu = new FXMLLoader(getClass().getResource("/views/menu-view.fxml"));
            Parent menu = loaderMenu.load();
            MenuController menuController = loaderMenu.getController();
            menuController.setJeu(jeu);

            root.setCenter(game);
            root.setTop(menu);

            // Afficher la nouvelle scène
            Stage stage = (Stage) startButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
            stage.setFullScreen(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void openCourse() {
        // Charger la vue des cours
        try {
            BorderPane root = new BorderPane();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/course-view.fxml"));
            Parent course = loader.load();

            FXMLLoader loaderMenu = new FXMLLoader(getClass().getResource("/views/menu-view.fxml"));
            Parent menu = loaderMenu.load();
            MenuController menuController = loaderMenu.getController();
            menuController.setJeu(jeu);

            root.setCenter(course);
            root.setTop(menu);

            // Afficher la nouvelle scène
            Stage stage = (Stage) courseButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
            stage.setFullScreen(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
