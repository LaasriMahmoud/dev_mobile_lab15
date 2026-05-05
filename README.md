# 📚 LAB 15 : Gestion des Étudiants avec SQLite Embarqué

## 🎯 Objectifs du Laboratoire
L'objectif de ce TP est de concevoir une application Android robuste permettant la gestion d'une liste d'étudiants stockée localement dans une base de données **SQLite**.

Vous apprendrez à :
1.  **Structurer un projet Android** en couches (Métier, Accès aux données, Présentation).
2.  **Utiliser `SQLiteOpenHelper`** pour automatiser la création et la mise à jour du schéma de base de données.
3.  **Implémenter le pattern Service** pour centraliser les opérations CRUD (Create, Read, Update, Delete).
4.  **Maîtriser les composants `Cursor` et `ContentValues`** pour manipuler les données SQL en Java.
5.  **Développer une interface utilisateur interactive** liée à une source de données locale.

---

## 🏗️ Architecture Technique

Le projet est organisé selon une architecture modulaire pour assurer la maintenabilité du code :

### 1. Couche Métier (`classes`)
- **`Etudiant.java`** : Classe POJO (Plain Old Java Object) représentant l'entité Étudiant avec ses attributs `id`, `nom` et `prenom`.

### 2. Couche Utilitaire (`util`)
- **`MySQLiteHelper.java`** : Hérite de `SQLiteOpenHelper`. C'est le point d'entrée technique de la base de données.
    - `onCreate()` : Crée la table `etudiant` lors du premier lancement de l'application.
    - `onUpgrade()` : Gère l'évolution du schéma (ici, une stratégie de réinitialisation simple).

### 3. Couche Service (`service`)
- **`EtudiantService.java`** : Contient toute la logique d'accès aux données.
    - `create(Etudiant e)` : Insertion sécurisée via `db.insert()`.
    - `findById(int id)` : Recherche précise via `db.query()` retournant un objet ou `null`.
    - `findAll()` : Extraction de tous les enregistrements via `db.rawQuery()`.
    - `delete(Etudiant e)` : Suppression par identifiant via `db.delete()`.

### 4. Couche Présentation (`app`)
- **`MainActivity.java`** : Gère les événements utilisateur (clics sur les boutons) et met à jour l'affichage.
- **`activity_main.xml`** : Interface graphique utilisant un `LinearLayout` vertical pour une saisie ergonomique.

---

## 🛡️ Bonnes Pratiques Implémentées

- **Encapsulation** : Les données sont protégées et accessibles uniquement via des getters/setters.
- **Sécurité des requêtes** : Utilisation de `selectionArgs` (le paramètre `?` dans les requêtes) pour prévenir les injections SQL.
- **Robustesse** : Gestion des erreurs de saisie (champs vides, formats d'ID invalides) via des blocs `try-catch` et des vérifications conditionnelles.
- **Gestion des ressources** : Fermeture systématique des instances `SQLiteDatabase` et `Cursor` pour éviter les fuites de mémoire.

---

## 🚀 Comment tester l'application ?

1.  **Ajouter un étudiant** : Saisissez un Nom et un Prénom, puis cliquez sur **Valider**. Un Toast confirmera l'ajout.
2.  **Vérifier via Logcat** : À chaque ajout, la liste complète des étudiants est affichée dans l'onglet **Logcat** d'Android Studio (filtrez par "Etudiant").
3.  **Rechercher** : Entrez l'ID (ex: 1) dans le champ correspondant et cliquez sur **Chercher**. Les informations apparaîtront en gras en bas de l'écran.
4.  **Supprimer** : Saisissez l'ID d'un étudiant existant et cliquez sur **Supprimer**. L'entrée sera retirée définitivement de la base `ecole`.

---

## 🔍 Dépannage Technique
- **ID inexistant** : L'application affiche un message d'erreur gracieux au lieu de crasher.
- **Base de données verrouillée** : Assurez-vous que chaque méthode du service ferme bien la connexion à la fin de son exécution.
- **Visualisation physique** : Vous pouvez extraire le fichier `ecole` situé dans `/data/data/projet.fst.ma.app/databases/` via le *Device File Explorer* pour l'ouvrir avec un logiciel comme *DB Browser for SQLite*.
