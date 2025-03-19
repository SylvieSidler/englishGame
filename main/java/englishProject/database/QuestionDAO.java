package englishProject.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {
    // Méthode pour récupérer les réponses à partir du thème
    public static List<String> getQuestionsByTheme(String theme) {
        List<String> questions = new ArrayList<>();
        String query = "SELECT answer FROM questions WHERE theme = ?";

        // Utilisation de l'URL de la base de données SQLite de DatabaseManager
        try (Connection conn = DriverManager.getConnection(DatabaseManager.getURL());
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set le thème dans la requête préparée
            stmt.setString(1, theme);
            ResultSet rs = stmt.executeQuery();

            // Parcours des résultats et ajout des réponses dans la liste
            while (rs.next()) {
                questions.add(rs.getString("answer"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }
}
