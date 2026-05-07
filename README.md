📘 Projet Spring Boot — Employé + Tests MockMvc
🎯 Objectif

Ce projet permet de :

Créer une API REST pour gérer les employés
Tester les API sans serveur avec MockMvc
Utiliser Mockito pour simuler le service
Valider les données automatiquement
🧱 Technologies
Java 21
Spring Boot 3
Spring Web
Spring Data JPA
H2 Database
JUnit 5
Mockito
MockMvc
📦 Fonctionnalités
👨‍💼 Employé
Ajouter un employé
Afficher tous les employés
Rechercher un employé par ID
📁 API REST
➤ GET /api/employes

Retourne la liste des employés

➤ GET /api/employes/{id}

Retourne un employé par ID

➤ POST /api/employes

Créer un employé

Exemple JSON :

{
"nom": "Salah",
"salaire": 3000,
"departement": "IT"
}
🧪 Tests MockMvc

On teste :

✔ Liste des employés (GET)
✔ Employé introuvable (404)
✔ Validation invalide (400)
🚨 Validation
nom → obligatoire (@NotBlank)
salaire → doit être > 0 (@Positive)
⚠️ Gestion des erreurs
404 → employé non trouvé
400 → données invalides
🗄️ Base de données
H2 (en mémoire)
Accessible via : /h2-console
▶️ Lancer le projet
mvn spring-boot:run
🧪 Lancer les tests
mvn test
📌 Résumé

Ce projet sert à apprendre :

API REST Spring Boot
Tests MockMvc
Mockito
Validation des données
Gestion des erreurs HTTP