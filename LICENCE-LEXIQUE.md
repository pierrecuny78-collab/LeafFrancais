# Formes françaises des catégories : source et licence

Le fichier `app/src/main/assets/lexique383-1.tsv` à `lexique383-6.tsv` (même fichier découpé en 6 parties pour le dépôt) est une adaptation de
**Lexique 3.83**, base de données lexicales du français de Boris New,
Christophe Pallier et contributeurs (lexique.org).

- Source : http://www.lexique.org/databases/Lexique383/Lexique383.tsv
  (SHA-256 du fichier source téléchargé le 19 décembre 2026 :
  `637ba37a767a66679c48371d673ece50cbf541b49a4e40e598963d4f3fbce52b`)
- Licence : **Creative Commons Attribution – Partage dans les mêmes
  conditions 4.0 International (CC BY-SA 4.0)** —
  https://creativecommons.org/licenses/by-sa/4.0/
- Référence à citer : New, B., Pallier, C., Brysbaert, M. et Ferrand, L.
  (2004), « Lexique 2 : A New French Lexical Database », *Behavior Research
  Methods, Instruments, & Computers*, 36 (3), 516-524.

## Modifications apportées pour LeafFrançais

- Conservation des seules colonnes utiles à l'application : graphie
  (`ortho`), lemme, catégorie grammaticale, genre, nombre, transcription
  phonémique Lexique, syllabation orthographique, informations verbales
  (`infover`) et fréquence d'usage (maximum des fréquences films et livres,
  par million de mots, arrondie à deux décimales).
- Tri des lignes par graphie normalisée (sans accents, minuscules) pour
  permettre une recherche dichotomique rapide hors ligne.
- Aucune ligne ajoutée, aucune forme inventée : 142 694 formes
  (graphie + lemme + catégorie), 125 653 graphies distinctes,
  46 947 lemmes.

Depuis la 0.3.1, il n'y a plus d'écran séparé pour ces formes : chacune est
rangée dans une catégorie de LeafFrançais (catégorie thématique de son lemme
quand il est défini dans l'application, sinon Noms, Verbes, Adjectifs,
Adverbes, Mots-outils ou Autres formes). Le rangement ne modifie aucune
ligne du fichier.

Cette adaptation est distribuée sous la même licence CC BY-SA 4.0.
Le reste de LeafFrançais (code, définitions rédigées pour l'application,
expressions et citations originales) n'est pas tiré de Lexique 3.83.
