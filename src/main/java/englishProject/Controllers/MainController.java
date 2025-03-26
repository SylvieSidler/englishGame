package englishProject.Controllers;

import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import englishProject.Jeu;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.geometry.Pos;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class MainController {

    // Instance unique pour le Singleton
    private static MainController instance;


    @FXML private ComboBox<String> zoneComboBox;
    @FXML private ComboBox<String> themeComboBox;
    @FXML private Button startButton;
    @FXML private Text title;
    private String selectedTheme;
    private String selectedZone;


    public void initialize() {
        // Initialisation des valeurs dans les ComboBox
        List<String> zones = QuestionDAO.getAllZones();
        zones.addFirst("All");
        List<String> themes = QuestionDAO.getAllThemes();
        themes.addFirst("All");
        zoneComboBox.getItems().addAll(zones);
        themeComboBox.getItems().addAll(themes);
        System.out.println("Title initialized: " + (title != null));
    }

    public static MainController getInstance() {
        if (instance == null) {
            instance = new MainController();
        }
        return instance;
    }


    @FXML private void start() { // to start the quiz
        setJeuStage();
        Stage stage = Jeu.getInstance().getStage();

        // Vérifie que l'utilisateur a bien sélectionné une zone et un thème
        selectedZone = zoneComboBox.getValue();
        selectedTheme = themeComboBox.getValue();
        openQuiz(stage);
    }

    @FXML public void course() { // to start the course
        setJeuStage();
        Stage stage = Jeu.getInstance().getStage();
        openCourse(stage);
    }


    public void openQuiz(Stage stage) { // open the quiz view
        if (selectedZone == null || selectedTheme == null) {
            selectedZone = "All";
            selectedTheme = "All";
        }

        /*System.out.println("Selected Zone: " + selectedZone);
        System.out.println("Selected Theme: " + selectedTheme);*/
        
        Jeu.getInstance().newJeu(selectedTheme, selectedZone);
        try {
            BorderPane root = new BorderPane();

            FXMLLoader loaderGame = new FXMLLoader(getClass().getResource("/views/game-view.fxml"));
            Parent game = loaderGame.load();
            // Passer l'instance du jeu au contrôleur du quiz
            GameController gameController = loaderGame.getController();
            gameController.setJeu(Jeu.getInstance());

            FXMLLoader loaderMenu = new FXMLLoader(getClass().getResource("/views/menu-view.fxml"));
            Parent menu = loaderMenu.load();
            MenuController menuController = loaderMenu.getController();
            menuController.setJeu(Jeu.getInstance());
            menuController.setGameOrCourse("isQuiz");

            root.setCenter(game);
            root.setTop(menu);

            // Afficher la nouvelle scène
            Scene scene = new Scene(root);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles/style.css")).toExternalForm());
            stage.setScene(scene);
            stage.show();
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void openCourse(Stage stage) { // open the course view
        try {
            BorderPane root = new BorderPane();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/course-view.fxml"));
            TabPane course = loader.load();

            FXMLLoader loaderMenu = new FXMLLoader(getClass().getResource("/views/menu-view.fxml"));
            Parent menu = loaderMenu.load();
            MenuController menuController = loaderMenu.getController();
            menuController.setJeu(Jeu.getInstance());
            menuController.setGameOrCourse("isCourse");

            root.setCenter(course);
            root.setTop(menu);
            BorderPane.setAlignment(course, Pos.CENTER);
            course.setMaxHeight(Double.MAX_VALUE);
            root.setMaxHeight(Double.MAX_VALUE);


            // Afficher la nouvelle scène
            Scene scene = new Scene(root);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles/style.css")).toExternalForm());
            stage.setScene(scene);
            stage.setWidth(1200);
            stage.setHeight(800);
            stage.show();
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setJeuStage() {
        Jeu.getInstance().setStage((Stage) startButton.getScene().getWindow());
//        System.out.println(Jeu.getInstance().getStage());
    }

    public void setTheme(String theme) {
        this.selectedTheme = theme;
    }

    public void setZone(String zone) {
        this.selectedZone = zone;
    }

    public String getTheme() {
        return selectedTheme;
    }

    public String getZone() {
        return selectedZone;
    }

    public void showEndGameView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/main-view.fxml"));
            Parent root = loader.load();

            Stage stage = Jeu.getInstance().getStage();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles/style.css")).toExternalForm());
            stage.setScene(scene);

            MainController controller = loader.getController();
            controller.updateEndGame();

            stage.show();
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateEndGame() {
        // Mettre à jour dynamiquement le texte du score
        int score = Jeu.getInstance().getGamesWon();
        int total = Jeu.getInstance().getGamesPlayed();
        title.setText("Congratulations! \nYour score is : " + score + "/" + total);
        startButton.setText("Continue playing");
    }

}
