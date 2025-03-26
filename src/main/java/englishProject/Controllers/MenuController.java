package englishProject.Controllers;

import englishProject.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.Random;
import java.util.Objects;

public class MenuController implements Observer {
    private Jeu jeu;

    @FXML MenuItem newG;
    @FXML MenuItem quit;
    @FXML MenuItem choose_zone;
    @FXML MenuItem choose_theme;
    @FXML MenuItem choose_nb_question;
    @FXML MenuItem show_course;
    @FXML MenuBar menuBar;

    @FXML
    private CheckMenuItem checkPlayersStats;
    @FXML
    private CheckMenuItem checkShowStats;


    public void quit(){
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Quit");
        confirm.setContentText("You are about to leave the game, are you sure you want to quit?");
        Optional<ButtonType> result = confirm.showAndWait();
        if(result.isPresent() && result.get()==ButtonType.OK){
            Platform.exit();
        }
        else{
            return;
        }
    }


    public void newGame() {
        ArrayList<Observer> observers = jeu.getObservers();
        try {
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("/views/dialog-view.fxml"));
            DialogPane dialogPane = fxmlLoader.load();

/*
            DialogController controller = fxmlLoader.getController();
*/
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle("Create New Game");
            dialog.setHeaderText("Create New Game");
            Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/write.png")));
            ImageView iv = new ImageView(image);
            iv.setFitHeight(50);
            iv.setFitWidth(50);
            iv.setPreserveRatio(true);
            dialog.setGraphic(iv);
            Optional<ButtonType> result = dialog.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                /*String theme = controller.getResultTheme();
                String zone = controller.getResultZone();
                int nbQuestion = controller.getResultNbQuestion();*/
            }

        } catch (Exception e) {
/*
            DialogController.showAlert("Not an integer", "There was an error in the game creation, please try again");
*/
            throw new RuntimeException(e);
        }

    }

    @FXML
    public void showCourse(){
        Stage stage = (Stage) menuBar.getScene().getWindow();
        MainController.getInstance().openCourse(stage);
    }

    @Override
    public void reagir() {
    }

    @Override
    public void setJeu(Jeu jeu) {
        this.jeu = jeu;
    }
}
