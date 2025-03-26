package englishProject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import englishProject.Controllers.MainController;
import englishProject.database.QuestionDAO; // Accès à la base de données
import javafx.stage.Stage;


public class Jeu {

    // Instance unique pour le Singleton
    private static Jeu instance;

    private ArrayList<Riddle> riddles;  // Liste ordonnée des énigmes
    private int currentIndex;      // Index de l'énigme actuelle
    private ArrayList<Integer> indexes; // liste des indexes random
    private int gamesPlayed;       // Nombre de parties jouées
    private int gamesWon;          // Nombre de parties gagnées
    private final ArrayList<Observer> observers;
    private static Stage stage;

    // Constructeur
    public Jeu() {
        riddles = new ArrayList<>();
        this.observers = new ArrayList<>();
        gamesPlayed = 0;
        gamesWon = 0;
        // loadRiddlesFromDatabase();  // Charger dans this.riddles les énigmes depuis la DB
        // newJeu();
    }

    public static Jeu getInstance() {
        if (instance == null) {
            instance = new Jeu();
        }
        return instance;
    }

    public void newJeu(String theme, String zone) {
        gamesPlayed = 0;
        gamesWon = 0;
        this.riddles = QuestionDAO.getRiddlesByZoneAndTheme(zone, theme);
        int max = this.riddles.size();
        indexes = IntStream.range(0, max) // Generates an IntStream of values from 0 to max - 1.
                    .boxed() // Convert int to Integer
                    .collect(Collectors.toCollection(ArrayList::new)); // Collects the elements into an ArrayList<Integer>.
        Collections.shuffle(indexes);
        currentIndex = 0 ;
        System.out.println("New jeu : " + theme + " - " + zone + " - " + max);
        System.out.println("liste d'indexes : " + this.indexes);
    }

    public void setStage(Stage stages) {
        stage = stages;
    }

    public Stage getStage() {
        return stage;
    }

    // Retourne l'énigme actuelle
    public Riddle getCurrentRiddle() {
        if (riddles.isEmpty()) {
            return null;  // Aucun jeu disponible
        }
        return riddles.get(indexes.get(currentIndex));
    }

    // Passer à l'énigme suivante TODO : gérer la fin de partie
    public int nextRiddle() {
        if (currentIndex < riddles.size() - 1) {
            currentIndex++;
            return 0;
        } else {
            System.out.println("\nFIN DE LA PARTIE\n");
            return 1;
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

    /*public ArrayList<Observer> getObservers() {
        return observers;
    }
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    public int getNumOfCurrentRiddle() {
        return riddles.size();
    }*/

    public String isCorrect(String answer) {
        Riddle currentRiddle = getCurrentRiddle();
        String correction = currentRiddle.getAnswer(); // correction

        if (answer.equalsIgnoreCase(correction)) { // Réponse correcte
            incrementGamesWon(); // ++ won & played
            return currentRiddle.getAnswer();
        } else {
            return "";
        }
    }

}
