# Correction du crash à l'ouverture (0.2.0 → 0.2.1)

## Cause prouvée dans l'APK livrée (pas une hypothèse)

L'APK 0.2.0 avait été assemblée à la main (aapt2 + kotlinc + d8) à partir d'un
sac de bibliothèques récupérées une par une, au lieu d'être compilée par Gradle.
Comptage direct dans les fichiers dex de l'APK livrée :

- 50 classes référencées mais absentes de l'APK (hors classes fournies par Android),
  dont 45 référencées par un appel de méthode ou un champ : le premier toucher
  lève `NoClassDefFoundError` et l'app se ferme dès l'ouverture.
- 22 classes `R` de bibliothèques absentes (`androidx.core.R$*`,
  `androidx.compose.ui.R$*`, `androidx.activity.R$id`, `androidx.material3.R$*`,
  `androidx.savedstate.R$id`, `androidx.startup.R$string`, …) : l'assemblage
  manuel ne générait que le `R` de l'application, pas ceux des bibliothèques.
- Versions incohérentes mélangées : Compose UI 1.6.0 avec Foundation/Animation/
  Runtime 1.7.0 et Material3 1.3.1, qui appellent des classes UI 1.7 absentes
  (`LinkAnnotation`, `DpSize`, `ClipEntry`, `TextGranularity`, …).
- Dépendances transitives manquantes : `lifecycle-viewmodel-savedstate`
  (`SavedStateHandleSupport`), `arch.core:core-runtime` (`ArchTaskExecutor`),
  `concurrent-futures`, `interpolator`, flatbuffer d'emoji2.
- Manifeste non fusionné : aucun provider de bibliothèque
  (androidx.startup, profileinstaller, emoji2) dans le manifeste final.
- Le manifeste, l'activité de lancement, l'icône et le multidex (minSdk 26,
  2 dex natifs) étaient, eux, corrects.

Le même comptage donne exactement 50 classes manquantes et les mêmes
22 classes `R` absentes dans LeafGIF 0.2.0 et LeafMeme 0.2.0 : même modèle
d'assemblage fautif, même crash dès l'ouverture dans les trois APK.

## Correction réutilisable pour les trois APK

1. Ne plus assembler à la main : compiler avec Gradle (AGP + BOM Compose),
   qui résout un jeu de versions cohérent, génère les classes `R` de toutes
   les bibliothèques, fusionne les manifestes et embarque les dépendances
   transitives.
2. Monter `versionCode` et `versionName`, garder le même `applicationId`,
   la même icône et la même signature que l'APK déjà installée, pour
   installer par-dessus sans désinstaller et sans perdre les données.
3. Vérifier le fichier livré lui-même : comptage des classes référencées
   mais absentes dans les dex = 0 (hors plateforme Android), classes `R`
   de bibliothèques présentes, manifeste fusionné, icône déclarée et
   présente, certificat de signature identique à l'APK précédente.
4. Lancer les tests unitaires et compiler Debug + Release avant livraison.
5. Écran d'erreur en vues Android simples (sans Compose) et journal de
   plantage écrit en synchrone, pour qu'un échec s'explique au lieu de
   fermer l'app en silence.

Résultat LeafFrançais 0.2.1 : voir le rapport de livraison (0 référence
manquante vérifiée dans l'APK finale, tests, Debug + Release, signature).
