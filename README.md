# DressUp : gestion de garde-robe et création de tenues

Projet Android du module Développement Mobile (EMSI, 2026-2027), groupe 5.

- EL FARISSI Amina
- EL MACHHABI Wissal
- EL OUARDI Salma

Ce dépôt contient le TP1 : les interfaces graphiques de l'application. Elles sont écrites en Java avec des layouts XML. Les données sont fictives et gardées en mémoire. La base de données arrivera au TP2.

## Fonctionnalités

| Écran | Ce qu'on peut y faire |
|---|---|
| Connexion | Saisir son e-mail et son mot de passe, cocher « Se souvenir de moi », ouvrir l'inscription |
| Inscription | Nom, e-mail, mot de passe, genre (RadioButton), date de naissance (DatePickerDialog) |
| Accueil | Nombre de vêtements et de tenues, boutons vers les autres écrans, menu d'options |
| Ma garde-robe | Liste des vêtements (ListView et adaptateur), filtre par catégorie (Spinner), bouton + |
| Ajouter / modifier | Formulaire avec EditText, Spinner, RadioButton, CheckBox et image d'aperçu |
| Détail d'un vêtement | Toutes les informations, PopupMenu Modifier / Supprimer, confirmation par AlertDialog |
| Créer une tenue | Choix d'un haut, d'un bas et de chaussures, aperçu, date et heure (DatePicker, TimePicker) |
| Mes tenues | Liste des tenues : un clic montre la composition, un appui long supprime |
| Profil | Informations de l'utilisateur (TableLayout), déconnexion avec confirmation |

Pour se connecter, n'importe quel e-mail contenant « @ » et un mot de passe d'au moins 4 caractères suffisent.

## Organisation du code

```
app/src/main/java/com/emsi/dressup/
├── activities/   les 9 écrans (une classe Java par écran)
├── models/       Vetement.java, Tenue.java (les objets manipulés)
├── adapters/     VetementAdapter.java (affiche une ligne de la liste des vêtements)
└── data/         DataRepository.java (les données fictives, partagées par tous les écrans)

app/src/main/res/
├── layout/       un fichier XML par écran, plus item_vetement.xml (une ligne de la liste)
├── menu/         menu_accueil.xml (menu d'options), popup_vetement.xml (PopupMenu)
├── drawable/     icônes et shapes (bg_bouton, bg_carte, bg_champ, bg_rond)
└── values/       strings.xml (tous les textes), colors.xml (couleurs), themes.xml (thème)
```

## Répartition du travail

| Membre | Fichiers |
|---|---|
| EL FARISSI Amina | LoginActivity, RegisterActivity, ProfilActivity et leurs layouts |
| EL MACHHABI Wissal | GardeRobeActivity (cycle de vie), AjoutVetementActivity, DetailVetementActivity, VetementAdapter, Vetement, DataRepository, item_vetement.xml, popup_vetement.xml |
| EL OUARDI Salma | AccueilActivity, CreationTenueActivity, TenuesActivity, Tenue, menu_accueil.xml, couleurs, thème, drawables, manifest |

Chaque fichier Java et XML commence par l'en-tête demandé (projet, fichier, description, responsable).

## Correspondance avec les consignes du TP

- **Composants :** TextView, EditText, Button, ImageView, ImageButton, RadioButton, CheckBox, Spinner, ListView.
- **Conteneurs :**
  - ConstraintLayout : connexion
  - LinearLayout : presque tous les écrans
  - FrameLayout : bouton + posé sur la liste de la garde-robe, aperçu de la tenue
  - TableLayout : profil
- **Données fictives :** les ArrayList de `DataRepository`, affichées avec ArrayAdapter dans une ListView et dans les Spinner.
- **Sélection d'un élément :** un clic sur un vêtement ouvre son détail, un clic sur une tenue affiche sa composition.
- **Actualisation de l'affichage :** `notifyDataSetChanged()` après un ajout, une modification ou une suppression (appelé dans `onResume`).
- **Navigation :** Intent entre les écrans. Les données passent avec `putExtra()`, puis `getStringExtra()` ou `getIntExtra()` (nom, e-mail, identifiant du vêtement, catégorie, nom de la tenue). Chaque écran a une flèche de retour.
- **Ressources :** textes dans strings.xml, couleurs dans colors.xml, 4 shapes, icônes vectorielles, thème commun `Theme.DressUp`.
- **Menus et boîtes de dialogue :**
  - ActionBar avec le titre de chaque écran
  - menu d'options à 3 actions (Profil, À propos, Déconnexion)
  - PopupMenu sur l'écran de détail
  - AlertDialog pour les confirmations
  - DatePickerDialog et TimePickerDialog
- **Cycle de vie :** `GardeRobeActivity` redéfinit `onStart`, `onResume`, `onPause`, `onStop` et `onDestroy`, plus `onSaveInstanceState` pour garder le filtre quand l'écran pivote.

## Lancer le projet

1. Dans Android Studio, faire **File → Open** et choisir le dossier `DressUp`.
2. Attendre la fin de la synchronisation Gradle (barre en bas). Si Android Studio propose d'installer un SDK ou de mettre à jour Gradle, accepter.
3. Choisir un émulateur ou un téléphone, puis cliquer sur **Run ▶**.

### Tester le cycle de vie

1. Ouvrir l'onglet **Logcat** et taper `CycleDeVie` dans le filtre.
2. Ouvrir « Ma garde-robe » et choisir une catégorie, par exemple « Bas ».
3. Faire pivoter l'écran. Le Logcat affiche `onPause → onStop → onDestroy → onCreate → onStart → onResume`, et un message confirme que le filtre a été conservé.

## Générer l'APK

1. Faire **Build → Generate Bundle(s) / APK(s) → Generate APK(s)**.
2. Une fois la génération terminée, cliquer sur **locate**. Le fichier est `app/build/outputs/apk/debug/app-debug.apk`.
3. Copier l'APK dans le dépôt GitHub (par exemple dans un dossier `apk/`) ou l'ajouter dans une Release.
