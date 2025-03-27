package englishProject.database;

import java.sql.*;

public class DatabaseManager {
    // Remplacer l'URL pour SQLite (base de données locale)
    private static final String URL = "jdbc:sqlite:english_project.db"; // Le fichier de base de données sera créé dans le répertoire de ton projet

    public void initialize() {
        initializeDatabase();
    }

    public static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {

            // Vérifier si la table "questions" existe avant de supprimer les données
            String checkTableExistsSQL = "SELECT name FROM sqlite_master WHERE type='table' AND name='questions';";
            ResultSet rs = stmt.executeQuery(checkTableExistsSQL);

            if (rs.next()) { // La table "questions" existe
                // Supprimer toutes les lignes et réinitialiser l'auto-incrémentation
                String deleteDataSQL = "DELETE FROM questions;";
                String resetAutoIncrementSQL = "DELETE FROM sqlite_sequence WHERE name='questions';";
                String vacuumSQL = "VACUUM;";
                stmt.execute(deleteDataSQL);
                stmt.executeUpdate(resetAutoIncrementSQL);
                stmt.execute(vacuumSQL);
            }

            // Créer la table si elle n'existe pas déjà
            String createTableSQL = "CREATE TABLE IF NOT EXISTS questions (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "image_path TEXT NOT NULL UNIQUE," + // Ajout de la contrainte UNIQUE
                    "answer TEXT NOT NULL," +
                    "explanation TEXT NOT NULL," +
                    "theme TEXT NOT NULL," +
                    "zone TEXT NOT NULL CHECK (zone IN ('England', 'Scotland', 'USA', 'Australia', 'Ireland', 'Canada', 'New Zealand'))" +
                    ");";
            stmt.execute(createTableSQL);

            System.out.println("Base de données initialisée avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static String getURL( ) {
        return URL;
    }
}
