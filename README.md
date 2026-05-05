# 🔐 LAB 15 : Plongée Profonde dans SQLite Embarqué (Explications Détaillées)

## 🎯 Introduction et Enjeux
Ce laboratoire ne se contente pas de stocker des données ; il met en place une véritable architecture **SGBD (Système de Gestion de Base de Données)** au sein d'une application mobile. L'utilisation de SQLite est une compétence critique : contrairement à une base de données distante, elle garantit que vos données sont disponibles **instantanément**, même sans connexion internet, avec une latence quasi nulle.

---

## 🧐 Analyse Détaillée du Code Source

### 1. La Fondation : `MySQLiteHelper.java`
Cette classe est le "maçon" de votre base de données. Elle hérite de `SQLiteOpenHelper`, un composant système qui gère le cycle de vie du fichier `.db`.

-   **`onCreate(SQLiteDatabase db)`** : Cette méthode ne s'exécute **qu'une seule fois** dans toute la vie de l'application (au premier lancement). Elle contient le script `CREATE TABLE`.
    -   `id INTEGER PRIMARY KEY AUTOINCREMENT` : Indique à SQLite de gérer lui-même la numérotation des étudiants.
-   **`onUpgrade(...)`** : Indispensable si vous modifiez la structure de votre table plus tard (ex: ajouter une colonne "Email"). Elle permet de migrer les données sans perte, ou comme ici, de repartir à zéro.

### 2. Le Cerveau : `EtudiantService.java`
C'est ici que réside toute l'intelligence "Data". Au lieu d'écrire du SQL partout dans vos activités, on centralise tout dans ce service.

-   **`ContentValues`** : Utilisé dans `create()` et `update()`. C'est un dictionnaire (clé/valeur) qui fait le pont entre vos objets Java et les colonnes SQL. C'est plus propre et plus sûr que de concaténer des chaînes de caractères.
-   **`Cursor`** : Le résultat d'une requête `SELECT`. C'est un pointeur qui parcourt les lignes de la base.
    -   `c.moveToFirst()` : Positionne le curseur sur le premier résultat.
    -   `c.getInt(0)`, `c.getString(1)` : Récupère les données par indice de colonne.
-   **Protection contre l'Injection SQL** : Remarquez l'usage de `new String[]{String.valueOf(id)}` dans `findById`. Cela empêche un utilisateur malveillant de casser votre base en saisissant des caractères spéciaux dans le champ ID.

### 3. Le Pilote : `MainActivity.java`
Elle lie l'interface graphique aux données.
-   **Validation des entrées** : Avant d'appeler le service, l'activité vérifie que les champs ne sont pas vides (`n.isEmpty()`). Cela évite de polluer la base avec des données inutiles.
-   **Gestion des Exceptions** : Les blocs `try-catch` autour de `Integer.parseInt()` préviennent les crashs si l'utilisateur tape du texte là où on attend un chiffre (ID).

---

## 🧪 Plan de Tests et Validation (Scénarios Réels)

Pour garantir la qualité de l'application, nous avons mis en place une batterie de tests manuels et automatisés.

### Scénario 1 : Ajout Nominal
1.  **Action** : Saisir "SAFI" / "Ahmed". Cliquer sur Valider.
2.  **Résultat attendu** : Toast "Étudiant ajouté", champs vidés, et une ligne apparaît dans le Logcat confirmant l'ID généré.

### Scénario 2 : Recherche par ID
1.  **Action** : Saisir l'ID "1" dans le champ ID. Cliquer sur Chercher.
2.  **Résultat attendu** : Le nom complet s'affiche en gras sous les boutons.

### Scénario 3 : Résilience aux erreurs
1.  **Action** : Laisser le champ ID vide et cliquer sur Supprimer.
2.  **Résultat attendu** : Un Toast prévient "Veuillez saisir un ID". L'application ne crashe pas.

### Scénario 4 : Suppression et Vérification
1.  **Action** : Chercher l'ID "2" (vérifier qu'il existe), puis cliquer sur Supprimer.
2.  **Résultat attendu** : Toast "Étudiant supprimé". Cliquer à nouveau sur Chercher pour le même ID doit renvoyer "Étudiant introuvable".

---

## 📁 Structure des Fichiers dans le Dépôt

```text
android/app/src/main/
├── java/projet/fst/ma/app/
│   ├── classes/Etudiant.java       <-- Le Modèle
│   ├── service/EtudiantService.java <-- Le CRUD
│   ├── util/MySQLiteHelper.java     <-- Le SQL Helper
│   └── MainActivity.java            <-- L'Interface
├── res/layout/activity_main.xml     <-- Le Design
└── AndroidManifest.xml              <-- Configuration
android/app/src/androidTest/         <-- Tests Automatisés (Unitaires)
```

---

## 💡 Conseils de Pro
-   **Persistance** : Même si vous éteignez le téléphone, les étudiants restent enregistrés. C'est la puissance de SQLite par rapport à une `ArrayList` en mémoire.
-   **Performance** : SQLite est extrêmement rapide pour des milliers d'entrées. Pour des millions, on utiliserait des index sur les colonnes.
-   **Migration** : Si vous voulez voir le contenu de la base "en vrai", utilisez l'outil **App Inspection** dans Android Studio pendant que l'app tourne !
