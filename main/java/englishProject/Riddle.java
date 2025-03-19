package englishProject;

public class Riddle {

    private String imagePath;  // Chemin vers l'image de l'énigme
    private String answer;     // Réponse correcte
    private String explanation; // Explication de la réponse
    private String theme;      // Thème de la question (ex: monuments, lieux, etc.)
    private String zone;       // Zone géographique (ex: GB, USA, etc.)

    // Constructeur de la classe Riddle
    public Riddle(String imagePath, String answer, String explanation, String theme, String zone) {
        this.imagePath = imagePath;
        this.answer = answer;
        this.explanation = explanation;
        this.theme = theme;
        this.zone = zone;
    }

    // Getters et Setters
    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }


}
