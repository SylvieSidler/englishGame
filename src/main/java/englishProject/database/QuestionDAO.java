package englishProject.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import englishProject.Riddle;

public class QuestionDAO {
    
    private static final String DB_URL = "jdbc:sqlite:english_project.db";
    
    // Méthode pour récupérer toutes les énigmes depuis la base de données
    public static ArrayList<Riddle> getAllRiddles() {
        ArrayList<Riddle> riddles = new ArrayList<>();
        String query = "SELECT DISTINCT image_path, answer, explanation, theme, zone FROM questions";

        try (Connection conn = DriverManager.getConnection(DB_URL);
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
    public static ArrayList<Riddle> getQuestionsByTheme(String theme) {
        ArrayList<Riddle> questions = new ArrayList<>();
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

    public static ArrayList<Riddle> getQuestionsByZone(String zone) {
        ArrayList<Riddle> questions = new ArrayList<>();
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
    public static ArrayList<String> getAllThemes() {
        ArrayList<String> themes = new ArrayList<>();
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

    public static ArrayList<String> getAllZones() {
        ArrayList<String> zones = new ArrayList<>();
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

    public static ArrayList<Riddle> getRiddlesByZoneAndTheme(String zone, String theme) {
        ArrayList<Riddle> riddles = new ArrayList<>();

        String query = "SELECT DISTINCT image_path, answer, explanation, theme, zone FROM questions WHERE 1=1";

        if (!"All".equals(zone)) {
            query += " AND zone = ?";
        }
        if (!"All".equals(theme)) {
            query += " AND theme = ?";
        }

        System.out.println("\nQuery: " + query);
        System.out.println("Zone: " + zone);
        System.out.println("Theme: " + theme);

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            int paramIndex = 1;
            if (!"All".equals(zone)) stmt.setString(paramIndex++, zone);
            if (!"All".equals(theme)) stmt.setString(paramIndex, theme);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                riddles.add(new Riddle(
                        rs.getString("image_path"),
                        rs.getString("answer"),
                        rs.getString("explanation"),
                        rs.getString("theme"),
                        rs.getString("zone")
                ));
            }
            return riddles;

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

}
