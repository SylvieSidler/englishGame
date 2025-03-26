package englishProject.Controllers;

import englishProject.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Optional;

public class MenuController implements Observer {
    private Jeu jeu;

    @FXML MenuItem newG;
    @FXML MenuItem quit;
//    @FXML MenuItem choose_zone;
//    @FXML MenuItem choose_theme;
//    @FXML MenuItem choose_nb_question;
    @FXML MenuItem show_course;
    @FXML MenuBar menuBar;

    /*@FXML
    private CheckMenuItem checkPlayersStats;
    @FXML
    private CheckMenuItem checkShowStats;*/

    @Override public void reagir() {}

    @Override public void setJeu(Jeu jeu) { this.jeu = jeu; }

    public void setGameOrCourse(String isQuiz) {
        if (isQuiz.equalsIgnoreCase("isQuiz")) {
            show_course.setText("Course");
        } else if (isQuiz.equalsIgnoreCase("isCourse")) {
            show_course.setText("Quiz");
        }
    }

    public void quit(){
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Quit");
        confirm.setContentText("You are about to leave the game, are you sure you want to quit?");
        Optional<ButtonType> result = confirm.showAndWait();
        if(result.isPresent() && result.get()==ButtonType.OK){
            Platform.exit();
        }
    }


    public void newGame() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("/views/dialog-view.fxml"));
            DialogPane dialogPane = fxmlLoader.load();
            DialogController controller = fxmlLoader.getController();

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.showAndWait();

            if (controller.isConfirmed()) {
                System.out.println("Quiz opened in MenuController");
                String theme = MainController.getInstance().getTheme();
                String zone = MainController.getInstance().getZone();
                // int nbQuestion = controller.getResultNbQuestion();

                MainController.getInstance().setZone(zone);
                MainController.getInstance().setTheme(theme);
                Stage stage = Jeu.getInstance().getStage();
                MainController.getInstance().openQuiz(stage);
                System.out.println("Quiz opened in MenuController - end");
            } else {
                System.out.println("User canceled");
            }


        } catch (Exception e) {
            DialogController.showAlert("Not an integer", "There was an error in the game creation, please try again");
            throw new RuntimeException(e);
        }

    }

    @FXML public void switchVue() {
        if (show_course.getText().equalsIgnoreCase("Course")) {
            Stage stage = (Stage) menuBar.getScene().getWindow();
            MainController.getInstance().openCourse(stage);
        } else if (show_course.getText().equalsIgnoreCase("Quiz")) {
            Stage stage = (Stage) menuBar.getScene().getWindow();
            MainController.getInstance().openQuiz(stage);
        }
    }


}
