package englishProject;

// import englishProject.Controllers.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {

        // Bibliotheque bibli = new Bibliotheque();
        // BibliothequeSingleton.getInstance().setBibliotheque(bibli);

        BorderPane root=new BorderPane();

        // FXMLLoader menuloader = new FXMLLoader(getClass().getResource("/menuStart.fxml"));
        // MenuStartController mc = new MenuStartController();
        // menuloader.setController(mc);
        // Parent menuBar = menuloader.load();

        // root.setTop(menuBar);

        FXMLLoader gameloader = new FXMLLoader(getClass().getResource("/menuStart.fxml"));
        Parent gameView = gameloader.load();

        root.setCenter(gameView);

        primaryStage.setTitle("Start View");
        primaryStage.setScene(new Scene(root,600,400));
        primaryStage.show();

    }

    // public Bibliotheque makeBibliotheque() {
    //     Directory director = new Directory();
    //     BibliothequeBuilder builder = new BibliothequeBuilder();
    //     director.constructBibliotheque3(builder);
    //     return builder.getProduct(); // Bibliotheque
    // }

    public static void main(String[] args) {

        launch(args);
    }

    /// TODO : par chatGPT
    /*
    package com.englishproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class EnglishProjectApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("views/menu-view.fxml"));
        Pane root = fxmlLoader.load();
        Scene scene = new Scene(root);

        // Appliquer le style moderne
        scene.getStylesheets().add(getClass().getResource("styles/style.css").toExternalForm());

        stage.setTitle("English Culture Quiz");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}*/

}
