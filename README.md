# Gestionnaire d'Arbre Généalogique — Java Swing (POO & MVC)

Application de bureau complète développée en **Java Swing** selon l'architecture **Modèle-Vue-Contrôleur (MVC)** permettant de modéliser, construire, vérifier et explorer un arbre généalogique. Réalisée dans le cadre d'un projet universitaire de Programmation Orientée Objet (Licence Informatique, 2ème année)[cite: 5, 7].

### Aperçu de l'interface (Java Swing)
<img width="650" alt="Interface Java Swing" src="https://github.com/user-attachments/assets/ae04482f-2fa2-49e2-89d5-6ce902820c51" />[cite: 11]

---

## Contexte et objectifs du projet

L'objectif est de concevoir une application robuste séparant strictement le stockage des données (Modèle), l'affichage graphique (Vues) et le traitement des actions utilisateur (Contrôleurs)[cite: 5, 7]. Le développement s'est déroulé en plusieurs étapes d'ingénierie logicielle :

1. **Modélisation UML :** Conception du diagramme de classes et des cardinalités entre entités (`Personne`, `Homme`, `Femme`, `Mariage`, `ArbreGenealogique`).
2. **Maquettage UI :** Réalisation de wireframes papier pour définir l'ergonomie des écrans de navigation, de saisie et de consultation[cite: 6].
3. **Développement orienté objet :** Implémentation des classes métier, des collections dynamiques et des algorithmes récursifs de parcours d'arbre.
4. **Développement graphique & événementiel :** Création des fenêtres Swing et branchement des contrôleurs via `ActionListener`[cite: 6, 7].

---

## Fonctionnalités détaillées

### 1. Saisie et construction de l'arbre (`VueSaisie`)
- **Création d'individus :** Saisie des informations d'état civil (`nom`, `prénom`, `sexe`, `date de naissance`, `date de décès` optionnelle) avec conversion et validation des formats de dates (`LocalDate`).
- **Création de liens familiaux :**
  - Ajout d'un **père** (`Homme`) ou d'une **mère** (`Femme`) à une personne existante[cite: 5, 7].
  - Enregistrement d'une union via la classe d'association **`Mariage`** (avec date de mariage et mise à jour réciproque des conjoints)[cite: 5, 7].
  - Ajout d'**enfants** avec mise à jour automatique des listes de descendance (`listEnfants`)[cite: 5, 7].
- **Contrôles de cohérence :** Vérification préalable avant toute insertion (empêche les doublons, vérifie la cohérence des sexes pour père/mère et contrôle la validité des liens)[cite: 5, 6, 7].

### 2. Consultation et recherche récursive (`VueConsultation`)
- **Visualisation de la structure :** Affichage textuel structuré et hiérarchique de l'arbre généalogique à partir de n'importe quel membre sélectionné.
- **Exploration des liens de parenté (algorithmes récursifs) :**
  - **Ancêtres (`getAncetres`) :** Remontée récursive des lignées paternelle et maternelle sur plusieurs générations[cite: 6, 7].
  - **Frères et sœurs (`getFreresSoeurs`) :** Identification de la fratrie partageant les mêmes parents[cite: 6, 7].
  - **Cousins (`getCousins`) :** Recherche des descendants des oncles et tantes[cite: 6, 7].
  - **Lien de parenté :** Calcul et affichage de la relation familiale entre deux individus de l'arbre[cite: 6, 7].

---

## Architecture logicielle (Modèle-Vue-Contrôleur)

L'application repose sur un découplage strict entre les trois couches :

| Couche | Classes principales | Responsabilités techniques |
| :--- | :--- | :--- |
| **Modèle** | `ArbreGenealogique`, `Personne`, `Homme`, `Femme`, `Mariage` | Stockage des membres (`Vector<Personne>`), gestion des unions (`Vector<Mariage>`), règles de validation et algorithmes récursifs de recherche[cite: 5, 6]. |
| **Vues** | `VuePrincipale`, `VueSaisie`, `VueConsultation`, `VueAfficherArbre` | Interfaces graphiques **Java Swing** (`JFrame`, `JPanel`, champs de texte, listes déroulantes `JComboBox` et boutons d'action)[cite: 6, 7]. |
| **Contrôleurs** | `ControleurPrincipal`, `ControleurSaisie`, `ControleurConsultation` | Implémentation de `ActionListener` : interception des clics, validation des formulaires, appels aux méthodes du modèle et rafraîchissement des vues[cite: 7]. |

### Diagramme de classes UML
<img width="450" alt="Diagramme de classes UML" src="https://github.com/user-attachments/assets/d76694bf-da26-4676-876a-2651fa24d3d2" />[cite: 11]

---

## Arborescence du dépôt

```text
Arbre-Genealogique-Java/
├── Main.java                     # Point d'entrée de l'application
├── ArbreGenealogique.java        # Gestion globale de l'arbre, recherches et vérifications
├── Personne.java                 # Classe mère (attributs d'état civil et parcours récursifs)
├── Homme.java                    # Sous-classe spécialisée héritant de Personne
├── Femme.java                    # Sous-classe spécialisée héritant de Personne
├── Mariage.java                  # Classe d'association gérant les unions et conjoints
├── ControleurPrincipal.java      # Navigation entre la vue principale, la saisie et la consultation
├── ControleurSaisie.java         # Logique de validation des formulaires et création des liens
├── ControleurConsultation.java   # Traitement des requêtes d'affichage et de parenté
└── README.md                     # Documentation technique du projet
