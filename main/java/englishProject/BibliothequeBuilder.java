package englishProject;

import englishProject.database.QuestionDAO;

public class BibliothequeBuilder {

    public void createDatabase() {

        /// zone : ('GB', 'USA', 'Australie', 'Irlande', 'Canada', 'Nouvelle-Zélande')

        QuestionDAO.addQuestion(
                "/images/big_ben.jpg",
                "Big Ben",
                "Big Ben is located in London and is a famous clock tower.",
                "monuments",
                "GB"
        );

    }

}
