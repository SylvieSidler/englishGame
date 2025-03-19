package englishProject;

import englishProject.database.QuestionDAO;

public class BibliothequeBuilder {

    public void createDatabase() {

    QuestionDAO.addQuestion(
            "/images/big_ben.jpg",
            "Big Ben",
            "Big Ben is located in London and is a famous clock tower.",
            "monuments",
            "GB");
    }
}
