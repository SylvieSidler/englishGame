# englishproject2.0



Projet pour découvrir la culture anglo-saxonne :\
trouver le pays anglo-saxon à partir d'une photo et/ou description d'un monument, évènements, ...

Langage utilisé : JavaFX et FXML

## Menu
- Choisir la zone géographique
- Choisir le thème
- Choisir le nombre de questions par partie
- (choisir une difficulté différente pour +/- de points)
- accéder à la partie cours
- Pouvoir quitter

## Page
Une image avec un textInput pour écrire le nom du pays correspondant + le nom du monument (1 point gagné pour chaque bonne réponse)

## Statistiques
Sur le côté avec les joueurs et les points

## Cours
Partie pour apprendre où toutes les solutions sont affichées (ex : les animaux de l'Australie affichés avec leur nom)

***
## Backend

### Bibliothèque de questions / réponses
- 1 question avec sa réponse associée
- tags correspondant au(x) thème(s), zone géographique

### Zone géographique
GB, USA, Australie, Irlande, Canada, Nouvelle-Zélande

### Thèmes à deviner
- monuments
- lieux
- évènements
- animaux (Australie)
- états (USA) / région / pays dans la zone géographique sélectionnée
- fleuves
- vêtements traditionnels (kilt, ...)
- nourriture et plats 

### Bonus :
3 essais possibles si pas réussis du 1er coup ⇨ moins de points gagnés


***

# Installation et lancement

Pour lancer le jeu, clonez ou télécharger ce projet.

En haut à droite, dans le menu 'Run' > 'Edit Configurations... ', ajoutez une nouvelle configuration.
Donnez un nom à la configuration ```Main``` et définissez le nom de la classe principale ```codeNames.Main```

Dans le menu 'Modify options', sélectionnez 'Add VM options' et dans le nouveau champ de texte, ajoutez la commande suivante :
```
--module-path %REPERTOIREJAVAFX%/lib --add-modules javafx.controls,javafx.fxml 
```
Où vous remplacez %REPERTOIREJAVAFX% par le chemin vers le répertoire sur lequel vous avez installé la librairie JavaFX.
La configuration devrait correspondre à l'image ci-dessous :
<img src="./Images_readme/Run_Edit-config.png" title="Configuration du lancement de l&#39;application" width="1000"/>

Appliquez les modifications et appuyez sur OK pour sortir du menu.

**Vous devriez maintenant pouvoir lancer le jeu avec `Main`.**

Si vous avez une erreur, il faudra vérifier que le dossier est bien considéré comme une source.
S'il ne l'est pas, rendez-vous dans les réglages File > Project Structure... >


Attention, il est important de quitter l'application proprement ! (Quit du menu)
