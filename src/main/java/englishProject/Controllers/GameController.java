package englishProject.Controllers;

import englishProject.Jeu;
import englishProject.Riddle; // Suppose que tu as une classe Riddle qui représente une question
import englishProject.Observer;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class GameController implements Observer {
        @FXML
        private ImageView imageHint;
        @FXML
        private TextField answerField;
        @FXML
        private Button submit;
        @FXML
        private Label correctionLabel;
        @FXML
        private Button nextButton;
        @FXML
        private Label statsLabel;

        private int tries = 0; // 0 à 3 : en train de trouver - 5 : trouvé
        private Jeu jeu; // Une référence à l'objet Jeu
        private Riddle currentRiddle; // L'énigme/question actuelle

        @FXML
        private void submit() {
            if (tries == 5) {
                return;
            }
            String answer = answerField.getText().trim(); // réponse donnée par le joueur
            String correction = jeu.isCorrect(answer);

            if (! correction.isEmpty()) { // Réponse correcte
                correctionLabel.setText("Well done, that's correct! \nIt's : " + correction + "\n" + currentRiddle.getExplanation());
                correctionLabel.setVisible(true);
                submit.setDisable(true);
                nextButton.setDisable(false);
                tries = 5;
            } else if (tries < 3) { // réessayer
                tries++;
                int remaining = 4-tries;
                correctionLabel.setText("Not quite, try again! (" + remaining + " remaining tries)");
                correctionLabel.setVisible(true);
            } else if (tries == 3) { // Après 3 essais, afficher la réponse correcte
                submit.setDisable(true);
                nextButton.setDisable(false);
                correctionLabel.setText("Well, you really should review that in the course section... \nHere's the answer : " + currentRiddle.getAnswer() + "\n" + currentRiddle.getExplanation());
                jeu.incrementGamesPlayed();
                tries = 5;
            }
        }

        @FXML
        private void next() {
            tries = 0;
            correctionLabel.setVisible(false);
            correctionLabel.setText("");
            nextButton.setDisable(true);
            submit.setDisable(false);
            if (jeu.nextRiddle() == 1) {
                MainController.getInstance().showEndGameView();
                return ;
            } // Avancer à l'énigme suivante
            currentRiddle = jeu.getCurrentRiddle(); // Initialiser avec la première énigme
            reagir();
        }

        private void majPhoto() {
            // Utilisation de chemin relatif pour l'image (assurez-vous que l'image est présente dans le bon répertoire)
            System.out.println("image " + jeu.getCurrentRiddle().getAnswer() + " : " + jeu.getCurrentRiddle().getImagePath());
            String imagePath = currentRiddle.getImagePath();
            try {
                imageHint.setImage(new Image(imagePath));
            } catch (Exception e) {
                imagePath = "/images/404.png";
                imageHint.setImage(new Image(imagePath));
                throw new RuntimeException(e);
            }
        }

        @Override
        public void reagir() {
            majPhoto();
            updateStats();
        }

        private void updateStats() {
            int gamesPlayed = jeu.getGamesPlayed();
            int gamesWon = jeu.getGamesWon();
            statsLabel.setText("\tStatistics\nGames won :\t\t" + gamesWon + "\nGames played :\t" + gamesPlayed);
        }

        @Override
        public void setJeu(Jeu jeu) {
            this.jeu = jeu;
            currentRiddle = jeu.getCurrentRiddle(); // Initialiser avec la première énigme
            if (currentRiddle == null) {
                System.out.println("current riddle == null (GameController.setJeu())");
            } else {
                majPhoto(); // Mettre à jour l'image de la première énigme
            }
            updateStats(); // Initialiser les statistiques
        }


}
