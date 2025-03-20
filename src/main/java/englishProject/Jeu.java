package englishProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import englishProject.database.QuestionDAO; // Accès à la base de données
import englishProject.BibliothequeBuilder;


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
        initDB();
        loadRiddlesFromDatabase();  // Charger les énigmes depuis la base de données
    }

    private void initDB() {
        BibliothequeBuilder.createDatabase();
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

    public int getCurrentIndex() {
        return currentIndex;
    }

    // Passer à l'énigme suivante
    public void nextRiddle() {
        // TODO : enlever la riddle de la liste quand on l'a fait -> ne pas pouvoir la refaire dans la meme partie
        if (!riddles.isEmpty()) {
            Random rand = new Random();
            int newIndex;

            do { // S'assurer que la nouvelle énigme est différente de l'actuelle
                newIndex = rand.nextInt(riddles.size()); // Sélection d'un index aléatoire
            } while (newIndex == currentIndex && riddles.size() > 1);

            currentIndex = newIndex;
        }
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
