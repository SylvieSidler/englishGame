package englishProject.Controllers;

import englishProject.Riddle;
import englishProject.database.QuestionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


public class CourseController {

    @FXML private TabPane zoneTabPane;
    private List<String> zones;
    private List<String> themes;

    private final Map<String, ComboBox<String>> themeComboBoxes = new HashMap<>();
    private final Map<String, ListView<VBox>> listViewMap = new HashMap<>();

    @FXML
    public void initialize() {
        zones = QuestionDAO.getAllZones();
        zones.add(0, "All");
        themes = QuestionDAO.getAllThemes();
        themes.add(0, "All");

        for (String zone : zones) {
            Tab tab = new Tab(zone);

            VBox contentBox = new VBox(10);
            contentBox.setPadding(new javafx.geometry.Insets(10));

            // Theme selection ComboBox
            ComboBox<String> themeComboBox = new ComboBox<>();
            themeComboBox.getItems().addAll(themes);
            themeComboBox.setValue("All");
            themeComboBox.setOnAction(event -> loadQuestions(zone));

            // ListView to display riddles
            ListView<VBox> listView = new ListView<>();
            listView.setStyle("-fx-padding: 5;");

            contentBox.getChildren().addAll(themeComboBox, listView);
            tab.setContent(contentBox);
            zoneTabPane.getTabs().add(tab);

            // Store references
            themeComboBoxes.put(zone, themeComboBox);
            listViewMap.put(zone, listView);
        }

        // Load initial questions only for "All"
        loadQuestions("All");
    }

    private void loadQuestions(String zone) {
        // Fetch only relevant riddles
        List<Riddle> riddles = "All".equals(zone) ? QuestionDAO.getAllRiddles() : QuestionDAO.getQuestionsByZone(zone);

        // Get the selected theme
        ComboBox<String> themeComboBox = themeComboBoxes.get(zone);
        if (themeComboBox == null) return;
        String selectedTheme = themeComboBox.getValue();

        // Filter by theme
        if (!"All".equals(selectedTheme)) {
            riddles = riddles.stream()
                    .filter(r -> r.getTheme().equalsIgnoreCase(selectedTheme))
                    .collect(Collectors.toList());
        }

        // Update ListView
        ListView<VBox> listView = listViewMap.get(zone);
        if (listView == null) return;
        listView.getItems().clear();

        // Only load a **LIMITED** number of riddles (e.g., 50 max)
        int maxRiddles = Math.min(50, riddles.size());
        for (int i = 0; i < maxRiddles; i++) {
            listView.getItems().add(createRiddleItem(riddles.get(i)));
        }
    }

    private VBox createRiddleItem(Riddle riddle) {
        VBox riddleBox = new VBox(10);
        riddleBox.setStyle("-fx-padding: 10; -fx-border-color: black; -fx-border-radius: 5; -fx-background-radius: 5;");

        Label answerLabel = new Label(riddle.getAnswer());
        answerLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);
        imageView.setCache(true); // Enable caching to reduce memory usage

        try {
            imageView.setImage(new Image(Objects.requireNonNull(getClass().getResourceAsStream(riddle.getImagePath())), 100, 100, true, true));
        } catch (Exception e) {
            imageView.setImage(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/404.png")), 100, 100, true, true));
        }

        Label explanationLabel = new Label(riddle.getExplanation());
        explanationLabel.setWrapText(true);

        riddleBox.getChildren().addAll(answerLabel, imageView, explanationLabel);
        return riddleBox;
    }
}
