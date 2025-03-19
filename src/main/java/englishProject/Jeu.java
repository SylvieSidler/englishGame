package englishProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import englishProject.database.QuestionDAO; // Accès à la base de données


public class Jeu {

        private List<Riddle> riddles;  // Liste des énigmes
        private int currentIndex;      // Index de l'énigme actuelle
        private int gamesPlayed;       // Nombre de parties jouées
        private int gamesWon;          // Nombre de parties gagnées

        // Constructeur
        public Jeu() {
            riddles = new ArrayList<>();
            currentIndex = 0;
            gamesPlayed = 0;
            gamesWon = 0;
            loadRiddlesFromDatabase();  // Charger les énigmes depuis la base de données
        }

        // Charger les énigmes depuis la base de données
        private void loadRiddlesFromDatabase() {
            List<Riddle> riddlesFromDb = QuestionDAO.getAllRiddles();  // Récupère toutes les énigmes
            this.riddles.addAll(riddlesFromDb);
        }

        // Retourne l'énigme actuelle
        public Riddle getCurrentRiddle() {
            if (riddles.isEmpty()) {
                return null;  // Aucun jeu disponible
            }
            return riddles.get(currentIndex);
        }

        // Passer à l'énigme suivante
        public void nextRiddle() {
            currentIndex = (currentIndex + 1) % riddles.size();  // Incrémente l'index, et le remet à zéro après la dernière question
        }

        // Incrémenter le nombre de parties gagnées
        public void incrementGamesWon() {
            gamesWon++;
            gamesPlayed++;
        }

        // Incrémenter le nombre de parties jouées
        public void incrementGamesPlayed() {
            gamesPlayed++;
        }

        // Retourner le nombre de parties jouées
        public int getGamesPlayed() {
            return gamesPlayed;
        }

        // Retourner le nombre de parties gagnées
        public int getGamesWon() {
            return gamesWon;
        }


}
