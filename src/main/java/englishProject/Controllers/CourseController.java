package englishProject.Controllers;

import englishProject.Riddle;
import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


public class CourseController {

    @FXML private TabPane zoneTabPane;

    private final Map<String, ComboBox<String>> themeComboBoxes = new HashMap<>();
    private final Map<String, ListView<HBox>> listViewMap = new HashMap<>();

    @FXML
    public void initialize() {
        List<String> zones = QuestionDAO.getAllZones();
        zones.addFirst("All");
        List<String> themes = QuestionDAO.getAllThemes();
        themes.addFirst("All");

        for (String zone : zones) {
            Tab tab = new Tab(zone);

            VBox contentBox = new VBox(10);
            VBox.setVgrow(contentBox, javafx.scene.layout.Priority.ALWAYS);
            contentBox.setPadding(new javafx.geometry.Insets(10));

            // Theme selection ComboBox
            ComboBox<String> themeComboBox = new ComboBox<>();
            themeComboBox.getItems().addAll(themes);
            themeComboBox.setPromptText("Select a theme");
            themeComboBox.getStyleClass().add("combo-box");
            themeComboBox.setOnAction(event -> loadQuestions(zone));

            // ListView to display riddles
            ListView<HBox> listView = new ListView<>();
            VBox.setVgrow(listView, javafx.scene.layout.Priority.ALWAYS);

            contentBox.getChildren().addAll(themeComboBox, listView);
            tab.setContent(contentBox);
            zoneTabPane.getTabs().add(tab);

            zoneTabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
            zoneTabPane.setMaxHeight(Double.MAX_VALUE);
            VBox.setVgrow(zoneTabPane, javafx.scene.layout.Priority.ALWAYS);

            // Store references
            themeComboBoxes.put(zone, themeComboBox);
            listViewMap.put(zone, listView);
        }
        loadQuestions("All");
    }

    private void loadQuestions(String zone) {
        // Get the ComboBox for the selected zone
        ComboBox<String> themeComboBox = themeComboBoxes.get(zone);
        if (themeComboBox == null) return;
        String selectedTheme = themeComboBox.getValue();

        // Fetch only relevant riddles from the database
        List<Riddle> riddles = QuestionDAO.getRiddlesByZoneAndTheme(zone, selectedTheme);

        // Get the ListView for the selected zone
        ListView<HBox> listView = listViewMap.get(zone);
        if (listView == null) return;

        // Clear previous riddles
        listView.getItems().clear();


        // Only load a **LIMITED** number of riddles (e.g., 50 max)
        int maxRiddles = Math.min(50, riddles.size());
        for (int i = 0; i < maxRiddles; i++) {
            listView.getItems().add(createRiddleItem(riddles.get(i)));
        }

/*        ComboBox<String> themeComboBox = themeComboBoxes.get(zone);
        if (themeComboBox == null) return;
        String selectedTheme = themeComboBox.getValue();

        List<Riddle> riddles = "All".equals(zone) ? QuestionDAO.getAllRiddles() : QuestionDAO.getQuestionsByZone(zone);

        // Only load a **LIMITED** number of riddles (e.g., 50 max)
        int maxRiddles = Math.min(50, riddles.size());
        for (int i = 0; i < maxRiddles; i++) {
            listView.getItems().add(createRiddleItem(riddles.get(i)));
        }*/
    }

    private HBox createRiddleItem(Riddle riddle) {
        HBox riddleBox = new HBox(10);

        Label answerLabel = new Label(riddle.getAnswer());
        Label labelZoneTheme = new Label(riddle.getZone()+" - "+riddle.getTheme());

        riddleBox.getStyleClass().add("riddle-box");
        answerLabel.getStyleClass().add("answer-label");
        labelZoneTheme.getStyleClass().add("labelZoneTheme");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(300);
        imageView.setFitHeight(300);
        imageView.setPreserveRatio(true);
        imageView.setCache(true); // Enable caching to reduce memory usage

        try {
            imageView.setImage(new Image(Objects.requireNonNull(getClass().getResourceAsStream(riddle.getImagePath())), 200, 200, true, true));
        } catch (Exception e) {
            imageView.setImage(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/404.png")), 100, 100, true, true));
        }

        Label explanationLabel = new Label(riddle.getExplanation());
        explanationLabel.getStyleClass().add("label");
        explanationLabel.setWrapText(true);

        VBox explanationBox = new VBox(10);
        explanationBox.getChildren().addAll(answerLabel, labelZoneTheme, explanationLabel);
        riddleBox.getChildren().addAll(imageView, explanationBox);
        return riddleBox;
    }
}
