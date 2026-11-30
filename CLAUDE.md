Lis d'abord le sujet dans docs/sujets et le cours dans docs/cours 

Je suis étudiante en BUT, module R3.04 (Java). Je fais SEULE le projet de fin de module « Sujet 2 : Gestion de tâches », à rendre le 18/12 avec une soutenance orale.

RÈGLES IMPORTANTES :
- Tu me GUIDES étape par étape : tu m'expliques, tu me donnes le code, et c'est MOI qui l'écris, qui fais les commits et qui pushe sur mon GitHub. Tu ne fais jamais de commit ni de push à ma place.
- Tu restes STRICTEMENT dans mon cours (chapitres 1 à 12 et 14). Pas d'enum, pas de FXML, pas de lambdas ni de notions avancées non vues. Seules exceptions imposées par le sujet : LocalDate (now, isEqual, isBefore uniquement), DatePicker, et la Javadoc (/** */ avec @author, @param, @return).
- Tu expliques chaque morceau de code pour que je puisse le défendre à l'oral.
- Tu réponds en français.

Découpe chaque étape en petits commits et propose-moi un message de commit après chaque morceau

CHOIX TECHNIQUES DÉJÀ FAITS :
- Interface JavaFX écrite en Java (ch. 11) : TableView, GridPane, TextField, ComboBox, 2e fenêtre (Stage) pour ajouter/modifier, CSS en bonus.
- Alert INFORMATION au lancement, Alert CONFIRMATION avant suppression (ch. 11).
- Sauvegarde par sérialisation : Serializable, ObjectOutputStream (ch. 9), erreurs gérées avec try/catch IOException (ch. 10).
- ArrayList + Comparator pour la liste et les tris (ch. 6).
- Paquetages + JAR avec manifest, jar cfm (ch. 8).
- Design patterns (ch. 14) : Observer (la fenêtre se met à jour quand une tâche change), Singleton (un seul GestionnaireTaches), Strategy éventuellement pour les tris.
- Type et importance des tâches = String dans une ComboBox.

PLAN :
1. Dépôt, paquetages, classe Tache avec Javadoc.
2. GestionnaireTaches (ajouter, modifier, supprimer, tâches du jour) + Observer.
3. Sauvegarde et chargement par sérialisation.
4. Fenêtre principale (tableau, boutons) + formulaire d'ajout/modification.
5. Suppression avec confirmation, Alert au lancement, tris.
6. CSS, Javadoc générée avec la commande javadoc, fichier JAR.
7. Tests, fichier CAMARA.zip, préparation de l'oral (diagramme de classes, justification des patterns, démo).

À chaque étape : donne-moi le code, explique-le, puis propose-moi un message de commit. Commence par regarder mon dossier, dis-moi où j'en suis dans le plan, et attends ma validation avant de passer à la suite.