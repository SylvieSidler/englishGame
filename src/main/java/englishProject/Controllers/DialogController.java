package englishProject.Controllers;

import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.List;

public class DialogController {

    @FXML private ComboBox<String> zoneComboBox;
    @FXML private ComboBox<String> themeComboBox;
    private boolean confirmed = false;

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

    public static void showAlert(String title, String message){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML public void cancel() {
        confirmed = false;

        Stage stage = (Stage) themeComboBox.getScene().getWindow();
        stage.close();
    }

    @FXML public void createNewGame() {
        confirmed = true;

        String selectedTheme = themeComboBox.getValue();
        String selectedZone = zoneComboBox.getValue();
        if (selectedTheme == null || selectedTheme.isEmpty() ) {
            selectedTheme = "All";
        }
        if (selectedZone == null || selectedZone.isEmpty()) {
            selectedZone = "All";
        }

        MainController.getInstance().setTheme(selectedTheme);
        MainController.getInstance().setZone(selectedZone);

        Stage stage = (Stage) themeComboBox.getScene().getWindow();
        stage.close();
    }


    public boolean isConfirmed() {
        return confirmed;
    }

    /*public int getResultNbQuestion(){
        int res = nbQuestion.getValue();
        if (res == 0){
            showAlert("Choice Box left empty", "A choice from the Choice Box should be selected");
        }
        return res;
    }*/


}
