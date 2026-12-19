# LeafFrançais

Dictionnaire français hors ligne, personnel et concentré : tout le français dans une seule APK.

## Contenu

- **Dictionnaire intégré** : plusieurs centaines de mots et expressions rédigés pour l'application
  (définitions originales, aucun dictionnaire commercial copié), classés en catégories :
  traits de caractère, verbes, adjectifs, émotions, nature, corps et santé, métiers, cuisine,
  sport, expressions, homophones, mots rares, arts et culture, société, voyage et lieux,
  noms du quotidien.
- **Recherche instantanée** sans accents (taper « ephemere » trouve « éphémère »),
  mot du jour, catégories colorées.
- **Fiche mot** : définition, nature, exemple, synonymes et antonymes quand ils sont renseignés,
  favori, note personnelle par mot.
- **Mes mots** : ajout, modification et suppression de ses propres mots, avec catégorie et collection.
  Les mots enregistrés par l'ancienne version (0.1.0, définitions chiffrées AES-GCM via
  AndroidKeyStore) sont relus dans leur format exact et migrés sans perte ; l'ancien
  enregistrement est conservé intact comme sauvegarde et n'est jamais effacé par l'application.
- **Notes de langue** libres, recherchables.
- **Révision** : cartes mémoire et quiz à choix multiples, avec score de session.
- **Favoris et historique** des mots consultés.
- **Export / import JSON** de ses mots, notes, favoris et notes par mot, sans doublons.
- **Couleurs propres à LeafFrançais** : palette signature « Tricolore douce » et autres palettes,
  clair / sombre / automatique, accent libre, catégories colorées, réglages persistés sur l'appareil.
- **Icône propre** : livre ouvert bleu-blanc-rouge, feuille verte en marque-page, fond bleu nuit.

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
