package englishProject.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import englishProject.Riddle;

public class QuestionDAO {

    // Méthode pour récupérer toutes les énigmes depuis la base de données
    public static List<Riddle> getAllRiddles() {
        List<Riddle> riddles = new ArrayList<>();
        String query = "SELECT image_path, answer, explanation, theme, zone FROM questions";

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:english_project.db");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String imagePath = rs.getString("image_path");
                String answer = rs.getString("answer");
                String explanation = rs.getString("explanation");
                String theme = rs.getString("theme");
                String zone = rs.getString("zone");

                Riddle riddle = new Riddle(imagePath, answer, explanation, theme, zone);
                riddles.add(riddle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return riddles;
    }


    // Méthode pour récupérer les réponses à partir du thème
    public static List<Riddle> getQuestionsByTheme(String theme) {
        List<Riddle> questions = new ArrayList<>();
        String query = "SELECT image_path, answer, explanation, zone FROM questions WHERE theme = ?";

        // Utilisation de l'URL de la base de données SQLite de DatabaseManager
        try (Connection conn = DriverManager.getConnection(DatabaseManager.getURL());
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set le thème dans la requête préparée
            stmt.setString(1, theme);
            ResultSet rs = stmt.executeQuery();

            // Parcours des résultats et ajout des réponses dans la liste
            while (rs.next()) {
                    String imagePath = rs.getString("image_path");
                    String answer = rs.getString("answer");
                    String explanation = rs.getString("explanation");
                    String zone = rs.getString("zone");

                    Riddle riddle = new Riddle(imagePath, answer, explanation, theme, zone);
                    questions.add(riddle);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    public static List<Riddle> getQuestionsByZone(String zone) {
        List<Riddle> questions = new ArrayList<>();
        String query = "SELECT image_path, answer, explanation, theme FROM questions WHERE zone = ?";

        // Utilisation de l'URL de la base de données SQLite de DatabaseManager
        try (Connection conn = DriverManager.getConnection(DatabaseManager.getURL());
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set le thème dans la requête préparée
            stmt.setString(1, zone);
            ResultSet rs = stmt.executeQuery();

            // Parcours des résultats et ajout des réponses dans la liste
            while (rs.next()) {
                String imagePath = rs.getString("image_path");
                String answer = rs.getString("answer");
                String explanation = rs.getString("explanation");
                String theme = rs.getString("theme");

                Riddle riddle = new Riddle(imagePath, answer, explanation, theme, zone);
                questions.add(riddle);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    // Méthode pour insérer une nouvelle question dans la base de données
    public static void addQuestion(String imagePath, String answer, String explanation, String theme, String zone) {
        String query = "INSERT INTO questions (image_path, answer, explanation, theme, zone) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:english_project.db");
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // On remplace les points d'interrogation dans la requête par les valeurs
            stmt.setString(1, imagePath);
            stmt.setString(2, answer);
            stmt.setString(3, explanation);
            stmt.setString(4, theme);
            stmt.setString(5, zone);

            // Exécution de la requête
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour récupérer toutes les énigmes depuis la base de données
    public static List<String> getAllThemes() {
        List<String> themes = new ArrayList<>();
        String query = "SELECT DISTINCT theme FROM questions";

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:english_project.db");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String theme = rs.getString("theme");
                themes.add(theme);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return themes;
    }

    public static List<String> getAllZones() {
        List<String> zones = new ArrayList<>();
        String query = "SELECT DISTINCT zone FROM questions";

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:english_project.db");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String zone = rs.getString("zone");
                zones.add(zone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return zones;
    }


}
