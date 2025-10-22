# 🚀  TodoMVC Automation Project (Selenium + TestNG + POM)

## 📋 Description

Ce projet est un framework d’automatisation de tests fonctionnels développé avec Selenium WebDriver et TestNG, visant à valider le bon fonctionnement d’une application web React ToDo App [TodoMVC Angular](https://todomvc.com/examples/angular/dist/browser/#/all).

Les tests simulent des interactions utilisateur réelles (ajout, suppression, sélection de tâches) et vérifient que le comportement de l’application est conforme aux attentes.

L’objectif est de démontrer une architecture de test moderne, maintenable et extensible, basée sur Maven.
---

## ⚙️ Technologies et versions

| Outil | Version | Rôle |
|-------|----------|------|
| Java | 17+ | Langage principal |
| Maven | 3.9+ | Gestion des dépendances |
| Selenium | 4.34.0 | Automatisation du navigateur |
| TestNG | 7.11.0 | Framework de test |
| POM (Page Object Model) | — | Architecture de séparation des pages |
| Chrome / Firefox / Edge | latest | Navigateurs supportés |

---

## 🗂️ Structure du projet

```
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

---

## 🧩 Installation

1. **Cloner le projet :**
   ```bash
   git clone https://github.com/<ton-repo>/todo-automation.git
   cd todo-automation
   ```

2. **Importer dans ton IDE préféré (Eclipse / IntelliJ)**  
   Sélectionne : `Import as Maven Project`

3. **Vérifie les dépendances :**
   ```bash
   mvn clean install
   ```

---

## 🚀 Exécution des tests

### ➤ Depuis Eclipse / IntelliJ
- Clique droit sur `testng.xml` → **Run As → TestNG Suite**

### ➤ Depuis la ligne de commande
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### ➤ Exemple de fichier `testng.xml`
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="TodoSuite">
    <parameter name="browser" value="chrome" />
    <test name="TodoTests">
        <classes>
            <class name="com.todo.tests.TodoTest"/>
        </classes>
    </test>
</suite>
```

---

## 🧱 Exemple d’architecture POM

### `BasePage.java`
- Initialise le WebDriver en fonction du navigateur.
- Charge les propriétés depuis `env-config.properties`.

### `Setup.java`
- Configure l’environnement avant chaque test (`@BeforeMethod`).
- Ferme le navigateur après chaque test (`@AfterMethod`).

### `TodoPage.java`
- Contient les localisateurs et les actions (ajouter un todo, vérifier un todo).

### `TodoTest.java`
- Teste l’ajout d’un élément todo et vérifie son affichage.

---

## ✅ Exemple de test exécuté

```java
@Test
public void testAddTodo() {
    todoPage = new TodoPage();
    String newTodo = "Learn Selenium";
    todoPage.addTodo(newTodo);
    Assert.assertTrue(todoPage.isTodoAdded(newTodo), "Todo item was not added!");
}
```

Résultat attendu :
```
[INFO] Test Passed: Todo item was successfully added.
```

## 🔁 Cycle de vie TestNG

@BeforeMethod : démarre le navigateur et ouvre l’application

@Test : exécute le scénario de test

@AfterMethod : nettoie l’environnement ou ferme le navigateur

---

## 📊 Rapports d’exécution

Les rapports TestNG sont automatiquement générés dans :
`test-output/index.html`

Ils affichent :

* ✅ Tests réussis / ❌ échoués
* ⏱️ Temps d’exécution
* ⚙️ Stacktrace en cas d’erreur
* 📚 Arborescence des classes et méthodes testées

---

## 🧠 Bonnes pratiques

- Utiliser **le pattern POM** pour séparer la logique de test et les interactions UI.
- Centraliser les propriétés dans `env-config.properties`.
- Utiliser des **assertions TestNG** (`Assert.assertTrue`, etc.).
- Exécuter les tests sur plusieurs navigateurs via `<parameter name="browser">`.

---

## 🧰 Commandes utiles Maven

| Commande | Description |
|-----------|-------------|
| `mvn clean` | Supprime les fichiers de build précédents |
| `mvn test` | Exécute les tests définis dans `testng.xml` |
| `mvn surefire-report:report` | Génère un rapport TestNG HTML |

---
## 👩‍💻 Auteur

Rahma Louati
 |Software QA Engineer – Test manuel & automatisé|


## 📄 Licence

Ce projet est open-source, librement réutilisable pour l’apprentissage et la pratique du test automatisé avec Selenium + TestNG.

---

