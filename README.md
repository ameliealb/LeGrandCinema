# 🎬 Cinéma – Réservation de séances (Java MVC)

Application console en Java pour gérer les séances d'un cinéma et réserver des places, développée selon l'architecture **MVC** avec un accès aux données via **JDBC** et **MySQL**.

> Projet réalisé dans le cadre du **BTS SIO option SLAM** – GRETA de Vannes, décembre 2026.

---

## ✨ Fonctionnalités

- **Programmation des séances** avec calcul de l'heure de fin et **refus des séances qui se chevauchent** dans une même salle.
- **Planning d'un film** sur la semaine.
- **Réservation de places** avec plusieurs tarifs (plein, réduit, enfant) dans une même réservation.
- **Suppléments** automatiques pour les salles **3D** et **IMAX**.
- **Contrôle de la capacité** de la salle : une réservation est refusée s'il ne reste pas assez de places.
- **Annulation** d'une réservation, dans la limite du délai autorisé.
- **Statistique** : taux de remplissage des séances sur une journée.

---

## 🏗️ Architecture

Le projet suit le patron **Modèle – Vue – Contrôleur** :

```
src/
├── model/        Classes métier (Film, Salle, Seance, Reservation, LigneReservation…) et enums
├── dao/          Interfaces DAO et leurs implémentations (DaoImpl) en JDBC
├── controller/   Contrôleur principal (menu) et un contrôleur par domaine
├── view/         Affichage console (ConsoleView)
└── util/         ConnectionFactory (connexion unique à la base)
```

Chaque couche a un rôle précis :

| Couche | Rôle |
|---|---|
| **model** | Représente les données de l'application. |
| **dao** | Seule couche qui contient du SQL. Les DAO lisent et écrivent en base, sans rien afficher. |
| **controller** | Contient la logique métier (règles sur les séances, les réservations…) et fait le lien entre les vues et les DAO. |
| **view** | Affiche les informations et lit les saisies au clavier. Aucune requête SQL. |
| **util** | Outils partagés, dont `ConnectionFactory`, qui fournit une seule connexion pour toute l'application. |

Un **contrôleur principal** affiche le menu et délègue chaque action au contrôleur du domaine concerné.

---

## 🛠️ Choix techniques

- **Java** et **JDBC**, avec des `PreparedStatement` pour toutes les requêtes (protection contre les injections SQL).
- **MySQL** pour la base de données.
- Une **interface DAO** et une classe **DaoImpl** par table.
- **`LocalDateTime`** pour les horaires, convertis avec la base via `toLocalDate()` et `Date.valueOf()`.
- **`BigDecimal`** pour les prix, stockés en `DECIMAL` dans la base, afin d'éviter les erreurs d'arrondi des `double`.
- **Transactions** pour enregistrer une réservation et ses lignes en une seule opération : tout est enregistré, ou rien.
- L'association « contenir » du MCD (n à n entre réservation et tarif, avec une quantité) devient la table **`ligne_reservation`**.
- L'équipement « 3D » ne pouvant pas être un nom d'enum en Java (il commence par un chiffre), il est représenté par **`TROIS_D`**, et la traduction est faite dans `SalleDaoImpl`.

---

## 🚀 Installation

### Prérequis

- Java (JDK) <!-- préciser la version utilisée, par ex. 17 ou 21 -->
- MySQL ou MariaDB
- Le pilote JDBC MySQL (MySQL Connector/J)

### Étapes

1. **Cloner le dépôt**
   ```bash
   git clone https://github.com/<compte>/<depot>.git
   ```

2. **Créer la base de données** en exécutant le script SQL fourni :
   ```bash
   mysql -u root -p < <chemin/vers/le/script>.sql
   ```

3. **Créer l'utilisateur MySQL** de l'application et lui donner les droits sur la base.

4. **Configurer la connexion** dans `util/ConnectionFactory` (URL, utilisateur, mot de passe).

5. **Lancer l'application** depuis votre IDE en exécutant la classe principale.

---

## 📸 Aperçu

| | |
|---|---|
| Séance refusée pour chevauchement | Planning d'un film sur la semaine |
| ![Chevauchement](captures/chevauchement.png) | ![Planning](captures/planning.png) |
| Réservation de 2 places Plein et 1 Réduit en salle 3D (37,50 €) | Réservation refusée : il ne reste qu'une place |
| ![Réservation](captures/reservation.png) | ![Capacité](captures/capacite.png) |
| Taux de remplissage des séances d'une journée | |
| ![Statistique](captures/statistique.png) | |

---

## 📚 Ce que ce projet nous a appris

- Passer d'un exemple à un seul contrôleur à une **application complète**, avec un contrôleur principal qui appelle plusieurs contrôleurs et plusieurs vues.
- Mettre en place des **règles métier** nombreuses : chevauchement des séances, capacité des salles, tarif enfant, suppléments 3D et IMAX, délai d'annulation.
- Utiliser les **transactions** JDBC.
- Écrire des **requêtes SQL plus avancées** : jointures entre séance, film et salle, calcul des places restantes avec `SUM`.
- Manipuler correctement les **dates** et les **montants** (`LocalDateTime`, `BigDecimal`).

---

## 👩‍💻 Équipe

| Membre | Contribution principale |
|---|---|
| **Amélie Bourdin** | Base de données (script SQL, utilisateur MySQL) et test de la connexion |
| **Bénédicte Quinqu** | MCD et interfaces DAO |
| **Manon Di Paola Chauvet** | Classes du modèle et enums |

Les classes **DaoImpl**, les **contrôleurs** et les **vues** ont été écrits à trois.
