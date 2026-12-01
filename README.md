# Gestionnaire d'Arbre Généalogique — Java Swing (POO & MVC)

Application de bureau développée en **Java Swing** selon l'architecture **Modèle-Vue-Contrôleur (MVC)** permettant de modéliser, saisir et consulter un arbre généalogique complet (projet universitaire, Licence 2ème année - Programmation Orientée Objet).

### Aperçu de l'interface (Java Swing)
<img width="650" alt="Interface Java Swing" src="https://github.com/user-attachments/assets/ae04482f-2fa2-49e2-89d5-6ce902820c51" />

<br><br>

### Diagramme de classes UML
<img width="450" alt="Diagramme de classes UML" src="https://github.com/user-attachments/assets/d76694bf-da26-4676-876a-2651fa24d3d2" />
---

## Fonctionnalités principales

- **Saisie et construction de l'arbre (`VueSaisie`) :**
  - Ajout d'individus avec contrôle des champs (nom, prénom, sexe, date de naissance, date de décès).
  - Création dynamique des liens familiaux : ajout d'un père, d'une mère, d'un conjoint (`Mariage`) ou d'un enfant avec mise à jour immédiate des relations.
- **Consultation et recherche récursive (`VueConsultation`) :**
  - Affichage structuré de l'arbre généalogique d'une personne sélectionnée.
  - Exploration des liens de parenté via des algorithmes récursifs : **ancêtres**, **frères et sœurs**, **cousins** et calcul du **lien de parenté**.
- **Vérification et intégrité des données :** Contrôle de cohérence lors de l'ajout des liens familiaux et gestion des erreurs de saisie.

---

## Architecture logicielle (MVC)

Le projet est découpé en trois couches indépendantes reliées par des `ActionListener` :

- **Modèle :** `ArbreGenealogique`, `Personne`, `Homme`, `Femme`, `Mariage` (gestion des entités, collections `Vector`, dates `LocalDate` et méthodes récursives de parcours).
- **Vues (Java Swing) :** `VuePrincipale`, `VueSaisie`, `VueConsultation`, `VueAfficherArbre` (conçues à partir de maquettes filaires et d'un diagramme de classes UML).
- **Contrôleurs :**
  - `ControleurPrincipal` : navigation entre les fenêtres et orchestration générale.
  - `ControleurSaisie` : validation des formulaires et création des liens familiaux.
  - `ControleurConsultation` : requêtes de recherche et affichage des résultats.

---

## Technologies et concepts mobilisés

- **Langage & Interface :** Java, Java Swing (`JFrame`, `JPanel`, `ActionListener`)
- **Conception :** Diagramme de classes UML, maquettage d'interfaces (wireframes), architecture MVC
- **Algorithmique & POO :** Encapsulation, héritage (`Homme` / `Femme` héritant de `Personne`), récursivité (recherche d'ancêtres et de cousins)

---

## Compilation et exécution

1. Télécharger ou cloner ce dépôt.
2. Ouvrir un terminal dans le dossier contenant les fichiers `.java`.
3. Compiler le projet :
   ```bash
   javac *.java
