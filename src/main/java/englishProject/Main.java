package englishProject;

import englishProject.database.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        DatabaseManager.initializeDatabase();
        BibliothequeBuilder.createDatabase(); /// première chose à faire : init la DB

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/views/menu-view.fxml"));
        Pane root = fxmlLoader.load();
        Scene scene = new Scene(root);

        // Appliquer le style
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles/style.css")).toExternalForm());

        primaryStage.setTitle("English Culture Quiz");
        primaryStage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/404.png"))));
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setWidth(Screen.getPrimary().getVisualBounds().getWidth());
        primaryStage.setHeight(Screen.getPrimary().getVisualBounds().getHeight());
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
    }


    public static void main(String[] args) {

        launch(args);
    }
}