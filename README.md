🚀 Selenium TestNG Automation Framework



📋 Description du projet



Ce projet est un framework d’automatisation de tests fonctionnels développé avec Selenium WebDriver et TestNG, visant à valider le bon fonctionnement d’une application web React ToDo App.



Les tests simulent des interactions utilisateur réelles (ajout, suppression, sélection de tâches) et vérifient que le comportement de l’application est conforme aux attentes.



L’architecture repose sur le Page Object Model (POM), garantissant lisibilité, modularité et maintenabilité du code. Cette approche facilite l’intégration continue (CI/CD) et rend le framework évolutif et robuste.



🎬 Démo





Exemple d’ajout et suppression d’une tâche dans la ToDo App.



⚙️ Technologies utilisées

Outil	Version	Rôle

Java	8+	Langage principal

Selenium WebDriver	4.34.0	Automatisation du navigateur

TestNG	7.11.0	Framework de test

Maven	3.9+	Gestion des dépendances et build

Page Object Model (POM)	—	Architecture de conception

Properties File	—	Gestion centralisée de la configuration

Chrome / Firefox / Edge	latest	Navigateurs supportés

🏗️ Architecture du framework

selenium-testNG/

│

├── pom.xml                        # Dépendances Maven

├── testng.xml                     # Configuration des suites de tests

│

├── src/

│   ├── main/java/com/todos/

│   │   ├── configs/

│   │   │   └── env-config.properties

│   │   ├── page/

│   │   │   └── TodoPage.java

│   │   ├── utils/

│   │       ├── BasePage.java

│   │       └── Setup.java

│   └── test/java/com/todo/tests/

│       ├── AddTodoTests.java

│       └── DeleteTodosTest.java

│

├── test-output/                    # Rapports TestNG HTML

└── target/                         # Dossier de build Maven



⚙️ Configuration et exécution

🧩 Prérequis



Java JDK 8 ou supérieur



Apache Maven



Google Chrome ou Edge



IDE Java (Eclipse ou IntelliJ IDEA)



🧭 Cloner le projet

git clone https://github.com/<votre-utilisateur>/selenium-testNG.git

cd selenium-testNG



⚙️ Configurer env-config.properties

url=https://todomvc.com/examples/react

browser=chrome  # Options: chrome, firefox, edge

todo1=Adopter de bonnes pratiques de test



▶️ Exécution des tests

Depuis Eclipse / IntelliJ



Clic droit sur testng.xml



Sélectionner Run As → TestNG Suite



Depuis la ligne de commande

mvn clean test -DsuiteXmlFile=testng.xml



Exemple de fichier testng.xml

<?xml version="1.0" encoding="UTF-8"?>

<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="TodoSuite">

&nbsp;   <parameter name="browser" value="chrome" />

&nbsp;   <test name="TodoTests">

&nbsp;       <classes>

&nbsp;           <class name="com.todo.tests.TodoTest"/>

&nbsp;       </classes>

&nbsp;   </test>

</suite>



🧱 Exemple d’architecture POM



BasePage.java



Initialise le WebDriver en fonction du navigateur



Charge les propriétés depuis env-config.properties



Setup.java



Configure l’environnement avant chaque test (@BeforeMethod)



Ferme le navigateur après chaque test (@AfterMethod)



TodoPage.java



Contient les localisateurs et les actions (ajouter un todo, vérifier un todo)



TodoTest.java



Teste l’ajout d’un élément todo et vérifie son affichage



✅ Exemple de test exécuté

@Test

public void testAddTodo() {

&nbsp;   todoPage = new TodoPage();

&nbsp;   String newTodo = "Learn Selenium";

&nbsp;   todoPage.addTodo(newTodo);

&nbsp;   Assert.assertTrue(todoPage.isTodoAdded(newTodo), "Todo item was not added!");

}





Résultat attendu :



\[INFO] Test Passed: Todo item was successfully added.



🧠 Bonnes pratiques



Utiliser le pattern POM pour séparer la logique de test et les interactions UI



Centraliser les propriétés dans env-config.properties



Utiliser des assertions TestNG (Assert.assertTrue, etc.)



Exécuter les tests sur plusieurs navigateurs via <parameter name="browser">



🧰 Commandes utiles Maven

Commande	Description

mvn clean	Supprime les fichiers de build précédents

mvn test	Exécute les tests définis dans testng.xml

mvn surefire-report:report	Génère un rapport TestNG HTML

🔁 Cycle de vie TestNG

Annotation	Rôle

@BeforeMethod	Lance le navigateur et ouvre l’application

@Test	Exécute le scénario de test

@AfterMethod	Ferme le navigateur et nettoie l’environnement

📊 Rapports d’exécution



Les rapports TestNG sont générés automatiquement :

test-output/index.html



Ils contiennent :



✅ Tests réussis / ❌ échoués



⏱️ Temps d’exécution



⚙️ Stacktrace en cas d’erreur



📚 Arborescence des classes et méthodes testées



🔄 Intégration Continue (CI/CD)



Ce framework peut être intégré dans une pipeline CI/CD :



Jenkins : exécution automatique à chaque commit



GitHub Actions : validation avant merge



Allure Reports (optionnel) : rapports enrichis avec captures d’écran



🔮 Évolutions futures



Ajout du support Allure Report (HTML + screenshots)



Exécution parallèle via Docker + Selenium Grid



Extension vers les tests API avec RestAssured



Ajout de DataProvider TestNG pour tests paramétrés



👩‍💻 Auteur



Rahma Louati

Software QA Engineer 



🧾 Licence



Ce projet est open-source, librement utilisable à des fins pédagogiques et professionnelles.

