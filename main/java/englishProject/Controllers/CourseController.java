package englishProject.Controllers;

import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.ComboBox;

public class CourseController {

    @FXML private ComboBox<String> themeComboBox;
    @FXML private ListView<String> courseListView;

    @FXML
    public void initialize() {
        themeComboBox.getItems().addAll("monuments", "lieux", "événements", "animaux", "états/régions", "fleuves", "vêtements traditionnels");
        themeComboBox.setOnAction(event -> loadCourseContent(themeComboBox.getValue()));
    }

    private void loadCourseContent(String theme) {
        courseListView.getItems().clear();
        courseListView.getItems().addAll(QuestionDAO.getQuestionsByTheme(theme));
    }

    /*private void loadCourseContent(String theme) {
        courseListView.getItems().clear();
        switch (theme) {
            case "monuments":
                courseListView.getItems().addAll("Big Ben", "Statue de la Liberté", "Sydney Opera House");
                break;
            case "lieux":
                courseListView.getItems().addAll("Grand Canyon", "Loch Ness", "Great Barrier Reef");
                break;
            case "événements": courseListView.getItems().addAll("Thanksgiving", "Anzac Day", "St. Patrick's Day");
                break;
            case "animaux":
                courseListView.getItems().addAll("Kangourou", "Koala", "Diable de Tasmanie");
                break;
            case "états/régions":
                courseListView.getItems().addAll("Californie", "Écosse", "Queensland");
                break;
            case "fleuves":
                courseListView.getItems().addAll("Thames", "Mississippi", "Murray River");
                break;
            case "vêtements traditionnels":
                    courseListView.getItems().addAll("Kilt", "Akubra Hat", "Cowboy Boots");
                break;
        }
    }*/

}
