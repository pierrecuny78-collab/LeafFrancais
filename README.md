# LeafFrançais

Dictionnaire français hors ligne, personnel et concentré : tout le français dans une seule APK.

## Contenu

- **Dictionnaire intégré** : 763 mots et expressions avec définitions rédigées pour l'application
  (définitions originales, aucun dictionnaire commercial copié), classés en 18 catégories thématiques
  (22 catégories au total dans l'application avec les formes rangées, voir ci-dessous) :
  traits de caractère, verbes, adjectifs, émotions, nature, corps et santé, métiers, cuisine,
  sport, expressions, homophones, mots rares, arts et culture, société, voyage et lieux,
  noms du quotidien, langue et grammaire, technologie et numérique.
- **Toutes les formes rangées dans les catégories** (0.3.1, plus d'écran séparé) :
  142 694 formes françaises (125 653 graphies distinctes, 46 947 lemmes), adaptation
  de Lexique 3.83 (lexique.org, licence CC BY-SA 4.0, voir `LICENCE-LEXIQUE.md`),
  compressées dans l'APK et chargées paresseusement, par pages, seulement quand une
  catégorie est ouverte, qu'une lettre est choisie ou qu'un mot est cherché, sans
  ralentir l'ouverture. Chaque forme appartient à exactement une des 22 catégories :
  la catégorie thématique de son lemme quand il a une fiche avec définition
  (Traits de caractère 271 entrées, Nature 169, Métiers 169…), sinon sa nature
  grammaticale (Noms 47 229 formes, Verbes 65 107 entrées, Adjectifs 26 761,
  Adverbes 1 811, Mots-outils 297, Autres formes 242). Compteurs réels affichés
  dès l'entrée, sur les catégories et les natures ; la somme des formes rangées
  vaut exactement 142 694, aucun mot perdu. La recherche globale trouve les fiches
  avec définitions et les formes ensemble, sans bouton séparé. Le français compte quelques centaines de milliers de mots selon
  ce que l'on compte : pas des centaines de millions, et aucun doublon n'est gonflé.
  Chaque forme donne son lemme, sa catégorie, son genre/nombre, ses syllabes, sa
  fréquence d'usage et, pour les verbes, toutes les formes fléchies attestées.
  Repère d'échelle réelle : le Wiktionnaire comptait au 1er novembre 2026
  445 182 lemmes français, 717 316 définitions, 731 822 exemples, 217 780
  prononciations audio et plus de 2 millions de pages avec formes conjuguées
  et pluriels. Stratégie LeafFrançais : formes légères embarquées hors ligne,
  définitions supplémentaires par packs JSON importables (format d'export,
  sans doublons), compteurs séparés et réels (lemmes / formes / définitions /
  exemples), jamais gonflés.
- **Recherche avancée** sans accents (taper « ephemere » trouve « éphémère ») :
  texte, catégorie, nature, lettre, favoris, récents, mes mots, recherche vocale,
  mot du jour, mot aléatoire, catégories colorées.
- **Fiche mot** : définition, nature, exemple, synonymes et antonymes quand ils sont renseignés,
  étymologie quand elle est bien établie, prononciation par synthèse vocale Android,
  favori, note personnelle par mot, mots liés cliquables.
- **Mes mots** : ajout, modification et suppression de ses propres mots, avec catégorie et collection.
  Les mots enregistrés par l'ancienne version (0.1.0, définitions chiffrées AES-GCM via
  AndroidKeyStore) sont relus dans leur format exact et migrés sans perte ; l'ancien
  enregistrement est conservé intact comme sauvegarde et n'est jamais effacé par l'application.
- **Notes de langue** libres, recherchables par titre, texte, catégorie et étiquettes,
  épinglables, duplicables, avec modèles « règle » et « phrase ».
- **Révision** : cartes mémoire, quiz à choix multiples, révision espacée simple
  (boîtes de Leitner 1 à 5 persistées), score et statistiques de session.
- **Conjugaisons** de plus de 90 verbes dans la fiche mot (présent, passé composé,
  imparfait, futur, conditionnel et impératif pour les verbes ajoutés ; réguliers générés
  proprement, irréguliers écrits explicitement), plus les formes fléchies attestées du
  formes attestées rangées dans les catégories pour les autres verbes ; traits de caractère filtrables en positifs/négatifs.
- **Expressions, citations et étymologie** : 40 expressions expliquées avec exemples,
  citations originales écrites pour l'application (aucun auteur inventé), origines de mots
  bien établies.
- **Jeux de mots** : défi quotidien stable, pendu, anagrammes, mot caché, dictée par
  synthèse vocale avec réponse écrite ou vocale, progression locale (XP, niveaux, badges).
- **Interface** : catégories en haut à toucher, filtres par lettre, mot aléatoire,
  liste ou grille dense, densité confortable/compacte, taille de texte réglable,
  animations ou mode calme, tri alphabétique/par catégorie/par longueur,
  appui long avec actions rapides, sélection multiple dans « Mes mots »,
  corbeille avec restauration et annulation après suppression, message d'accueil
  personnalisable, journal de plantage lisible dans les réglages.
- **Favoris et historique** des mots consultés.
- **Export / import JSON** (format 2, ancien format 1 toujours lu) de ses mots, notes
  épinglées et étiquetées, favoris, notes par mot, XP et boîtes de révision, sans doublons.
- **Couleurs propres à LeafFrançais** : palette signature « Tricolore douce » et autres palettes,
  clair / sombre / automatique, accent libre, catégories colorées, réglages persistés sur l'appareil.
- **Icône propre** : même forme et même taille que LeafMath, bleu ciel `#7DD3FC`.

Tout reste local sur le téléphone : aucun compte, aucun réseau.

## Installation

Installer la nouvelle APK **par-dessus** l'ancienne, sans jamais désinstaller l'application
(la désinstallation effacerait les mots et notes enregistrés localement).
La signature Debug produite par GitHub Actions n'est pas stable : si Android refuse la mise à
jour à cause de la signature, s'arrêter et le signaler, sans désinstaller.

## Développement

Kotlin / Jetpack Compose, `com.leafvibe.leaffrancais`.
Le workflow GitHub Actions compile la branche ou la PR en cours, lance les tests unitaires,
puis compile Debug et Release et publie les artefacts.
