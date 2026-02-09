# GestionClasse
Application de Gestion de Classe en Java utilisant le modèle MVC (Model-View-Controller)

## 📋 Description

Cette application permet de gérer une classe d'étudiants avec plusieurs fonctionnalités accessibles depuis un écran de démarrage. L'architecture MVC assure une bonne cohésion du code en séparant clairement les responsabilités.

## 🏗️ Architecture MVC

### Model (Modèle)
- **Student** : Représente un étudiant avec ses informations personnelles, notes et présences
- **Classe** : Représente une classe contenant une liste d'étudiants

### View (Vue)
- **MainMenuView** : Menu principal avec sélection des fonctionnalités
- **StudentManagementView** : Interface pour gérer les étudiants
- **GradeManagementView** : Interface pour gérer les notes
- **AttendanceView** : Interface pour gérer la présence
- **StatisticsView** : Interface pour afficher les statistiques

### Controller (Contrôleur)
- **MainController** : Orchestre l'application et coordonne les autres contrôleurs
- **StudentController** : Gère la logique des opérations sur les étudiants
- **GradeController** : Gère la logique des notes
- **AttendanceController** : Gère la logique de la présence

## ✨ Fonctionnalités

### 1. Gestion des Étudiants
- ➕ Ajouter un étudiant (nom, prénom, âge)
- 📋 Afficher tous les étudiants
- ✏️ Modifier les informations d'un étudiant
- 🗑️ Supprimer un étudiant

### 2. Gestion des Notes
- ➕ Ajouter une note pour un étudiant dans une matière
- 📊 Afficher les notes d'un étudiant
- 📈 Afficher les moyennes de tous les étudiants
- 🧮 Calcul automatique de la moyenne générale

### 3. Gestion de la Présence
- ✅ Marquer la présence d'un étudiant
- ❌ Marquer l'absence d'un étudiant
- 📑 Afficher le registre de présence complet
- 📊 Calcul automatique du taux de présence

### 4. Statistiques de la Classe
- 📊 Informations générales de la classe
- 🏆 Affichage du meilleur étudiant
- 📈 Taux de présence moyen de la classe
- 📉 Moyenne générale de la classe

## 🚀 Compilation et Exécution

### Compilation
```bash
cd src
javac Main.java model/*.java view/*.java controller/*.java
```

### Exécution
```bash
cd src
java Main
```

## 📁 Structure du Projet

```
GestionClasse/
├── src/
│   ├── Main.java                    # Point d'entrée de l'application
│   ├── model/
│   │   ├── Student.java             # Modèle Étudiant
│   │   └── Classe.java              # Modèle Classe
│   ├── view/
│   │   ├── MainMenuView.java        # Vue menu principal
│   │   ├── StudentManagementView.java
│   │   ├── GradeManagementView.java
│   │   ├── AttendanceView.java
│   │   └── StatisticsView.java
│   └── controller/
│       ├── MainController.java      # Contrôleur principal
│       ├── StudentController.java
│       ├── GradeController.java
│       └── AttendanceController.java
├── README.md
└── .gitignore
```

## 💡 Principes de Cohésion

L'application respecte les principes de cohésion suivants :

1. **Séparation des responsabilités** : Le modèle MVC sépare clairement les données (Model), l'interface utilisateur (View) et la logique métier (Controller)

2. **Encapsulation** : Chaque classe a une responsabilité unique et bien définie

3. **Réutilisabilité** : Les composants peuvent être facilement réutilisés ou modifiés

4. **Maintenabilité** : L'architecture facilite l'ajout de nouvelles fonctionnalités

## 📝 Exemple d'Utilisation

```
1. Démarrer l'application
2. Choisir "Gestion des étudiants" (option 1)
3. Ajouter des étudiants
4. Retourner au menu principal
5. Choisir "Gestion des notes" (option 2)
6. Ajouter des notes pour les étudiants
7. Afficher les moyennes
8. Choisir "Statistiques" (option 4) pour voir les résultats
```

## 🛠️ Prérequis

- Java JDK 8 ou supérieur
- Terminal/Console pour l'exécution

## 📄 Licence

Ce projet est un exemple éducatif d'application MVC en Java.
