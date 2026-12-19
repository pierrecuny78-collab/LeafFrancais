package com.leafvibe.leaffrancais

/**
 * Expressions, citations et étymologie de LeafFrançais 0.3.0.
 * Explications rédigées pour l'application. Les citations sont originales,
 * écrites pour LeafFrançais : aucune citation d'auteur n'est inventée ou
 * attribuée à tort. L'étymologie ne contient que des origines bien établies
 * et formulées prudemment.
 */
data class ExpressionEntry(val text: String, val meaning: String, val example: String, val theme: String)

val EXPRESSIONS: List<ExpressionEntry> = listOf(
    ExpressionEntry("avoir le mot sur le bout de la langue", "Être sur le point de retrouver un mot que l'on cherche.", "J'ai le mot sur le bout de la langue, attends…", "Langue"),
    ExpressionEntry("prendre la parole", "Commencer à parler devant d'autres personnes.", "Elle prend la parole avec calme.", "Langue"),
    ExpressionEntry("tourner sa langue sept fois dans sa bouche", "Réfléchir avant de parler pour éviter de dire une bêtise.", "Tourne ta langue sept fois dans ta bouche avant de répondre.", "Langue"),
    ExpressionEntry("parler à cœur ouvert", "Parler sincèrement, sans cacher ce que l'on ressent.", "Ils ont parlé à cœur ouvert toute la soirée.", "Émotions"),
    ExpressionEntry("avoir le cœur léger", "Se sentir soulagé et joyeux, sans souci.", "Après l'examen, elle avait le cœur léger.", "Émotions"),
    ExpressionEntry("avoir le cœur gros", "Être triste, sur le point de pleurer.", "En disant au revoir, il avait le cœur gros.", "Émotions"),
    ExpressionEntry("garder la tête froide", "Rester calme et lucide dans une situation difficile.", "Garde la tête froide et relis la consigne.", "Calme"),
    ExpressionEntry("perdre la tête", "Ne plus réfléchir calmement, paniquer ou oublier l'essentiel.", "Ne perds pas la tête pour une petite erreur.", "Calme"),
    ExpressionEntry("se creuser la tête", "Réfléchir intensément pour trouver une solution.", "Je me creuse la tête sur cette anagramme.", "Effort"),
    ExpressionEntry("mettre la charrue avant les bœufs", "Faire les choses dans le mauvais ordre, commencer par la fin.", "Apprends d'abord les bases, ne mets pas la charrue avant les bœufs.", "Effort"),
    ExpressionEntry("petit à petit, l'oiseau fait son nid", "Avec patience et régularité, on arrive à construire de grandes choses.", "Cinq mots par jour : petit à petit, l'oiseau fait son nid.", "Effort"),
    ExpressionEntry("avoir du fil à retordre", "Avoir une tâche difficile ou une personne compliquée à gérer.", "Ce verbe irrégulier m'a donné du fil à retordre.", "Effort"),
    ExpressionEntry("être au pied du mur", "Ne plus pouvoir reculer, devoir décider ou agir.", "Au pied du mur, elle a choisi de recommencer.", "Décision"),
    ExpressionEntry("prendre le taureau par les cornes", "Affronter directement un problème difficile.", "Prends le taureau par les cornes et attaque le chapitre.", "Décision"),
    ExpressionEntry("tourner la page", "Laisser derrière soi un épisode passé pour avancer.", "Après cet échec, il a tourné la page.", "Décision"),
    ExpressionEntry("ouvrir une nouvelle page", "Commencer une nouvelle étape de sa vie ou d'un projet.", "Ce carnet ouvre une nouvelle page de son apprentissage.", "Décision"),
    ExpressionEntry("avoir l'œil", "Savoir repérer vite ce qui compte ou ce qui ne va pas.", "Pour les fautes d'accord, elle a l'œil.", "Attention"),
    ExpressionEntry("ne pas perdre le fil", "Continuer à suivre une idée ou une histoire sans se laisser distraire.", "Relis le paragraphe pour ne pas perdre le fil.", "Attention"),
    ExpressionEntry("être tout ouïe", "Écouter avec une très grande attention.", "Raconte, je suis tout ouïe.", "Attention"),
    ExpressionEntry("avoir la main heureuse", "Faire le bon choix, souvent avec un peu de chance.", "Tu as eu la main heureuse en choisissant ce livre.", "Chance"),
    ExpressionEntry("tomber à pic", "Arriver exactement au bon moment.", "Ton aide tombe à pic, je bloquais sur cette phrase.", "Chance"),
    ExpressionEntry("avoir le vent en poupe", "Être porté par une période favorable, réussir facilement.", "En ce moment, ton projet a le vent en poupe.", "Chance"),
    ExpressionEntry("remettre à plus tard", "Repousser une tâche à un autre moment.", "Ne remets pas ta révision à plus tard.", "Temps"),
    ExpressionEntry("prendre son temps", "Faire les choses sans se presser, à son rythme.", "Prends ton temps, la précision compte plus que la vitesse.", "Temps"),
    ExpressionEntry("en un clin d'œil", "Très vite, presque instantanément.", "Elle a trouvé la réponse en un clin d'œil.", "Temps"),
    ExpressionEntry("à la longue", "Avec le temps, après une longue durée.", "À la longue, les mots reviennent tout seuls.", "Temps"),
    ExpressionEntry("mettre les points sur les i", "Préciser clairement les choses pour éviter tout malentendu.", "Mettons les points sur les i avant de commencer.", "Clarté"),
    ExpressionEntry("appeler un chat un chat", "Dire les choses simplement, par leur vrai nom.", "Appelons un chat un chat : il faut réviser.", "Clarté"),
    ExpressionEntry("voir le bout du tunnel", "Commencer à apercevoir la fin d'une période difficile.", "Après des semaines d'effort, elle voit le bout du tunnel.", "Espoir"),
    ExpressionEntry("garder espoir", "Continuer à croire qu'une bonne issue est possible.", "Garde espoir, chaque jour compte.", "Espoir"),
    ExpressionEntry("avoir des étoiles dans les yeux", "Être émerveillé ou très enthousiaste.", "En découvrant la bibliothèque, il avait des étoiles dans les yeux.", "Émotions"),
    ExpressionEntry("rire aux éclats", "Rire très fort et de bon cœur.", "La chute de l'histoire les a fait rire aux éclats.", "Émotions"),
    ExpressionEntry("se faire une montagne de quelque chose", "Exagérer la difficulté d'une tâche.", "Ne te fais pas une montagne de cette dictée.", "Calme"),
    ExpressionEntry("avoir la tête ailleurs", "Être distrait, penser à autre chose.", "Aujourd'hui, j'ai la tête ailleurs, je relis lentement.", "Attention"),
    ExpressionEntry("être sur la bonne voie", "Avancer dans la bonne direction.", "Tes réponses montrent que tu es sur la bonne voie.", "Effort"),
    ExpressionEntry("faire de son mieux", "Fournir le meilleur effort possible.", "Fais de ton mieux, c'est déjà beaucoup.", "Effort"),
    ExpressionEntry("ne pas baisser les bras", "Ne pas abandonner malgré la difficulté.", "Ne baisse pas les bras au premier obstacle.", "Effort"),
    ExpressionEntry("reprendre son souffle", "Faire une pause pour récupérer avant de continuer.", "Reprends ton souffle, puis continue la lecture.", "Calme"),
    ExpressionEntry("avoir le sourire", "Être de bonne humeur, paraître joyeux.", "Elle a le sourire depuis ce matin.", "Émotions"),
    ExpressionEntry("dire merci du fond du cœur", "Remercier avec une sincérité profonde.", "Merci du fond du cœur pour ton aide.", "Émotions")
)

/** Citations originales écrites pour LeafFrançais (aucun auteur célèbre inventé). */
val CITATIONS_LEAF: List<String> = listOf(
    "Un mot appris aujourd'hui est une porte de plus dans ta maison intérieure.",
    "La langue grandit comme un jardin : un peu d'eau chaque jour vaut mieux qu'un déluge rare.",
    "Dire juste, c'est déjà penser clair.",
    "Chaque phrase relue lentement laisse une trace durable.",
    "Le vocabulaire n'est pas un trésor fermé, c'est une boîte à outils ouverte.",
    "On ne maîtrise pas une langue en un jour, on l'habite jour après jour.",
    "Un petit mot précis vaut mieux qu'un long discours confus.",
    "Écouter une phrase, c'est déjà commencer à l'apprendre.",
    "La curiosité est la meilleure des professeures de langue.",
    "Écrire une ligne par jour fait, en un an, un vrai carnet de vie.",
    "Les erreurs sont des panneaux, pas des murs.",
    "Qui nomme bien les choses voit le monde un peu plus net.",
    "La patience conjugue tous les verbes difficiles.",
    "Un dictionnaire personnel raconte aussi l'histoire de celui qui l'écrit.",
    "Parler doucement n'empêche pas de dire fort l'essentiel.",
    "Chaque synonyme est une autre lumière sur la même idée.",
    "Lire, c'est emprunter les yeux d'un autre le temps d'une page.",
    "Le mot juste arrive souvent après trois essais courageux.",
    "Une langue vivante se nourrit de questions.",
    "Garde tes mots comme des graines : certains fleuriront plus tard."
)

data class EtymologyEntry(val word: String, val origin: String)

val ETYMOLOGIES: List<EtymologyEntry> = listOf(
    EtymologyEntry("alphabet", "Formé des noms des deux premières lettres grecques : alpha et bêta."),
    EtymologyEntry("école", "Du grec skholè, qui désignait d'abord le loisir studieux, puis le lieu d'étude."),
    EtymologyEntry("téléphone", "Du grec tèle, « loin », et phônè, « voix » : la voix portée au loin."),
    EtymologyEntry("photographie", "Du grec phôs, « lumière », et graphein, « écrire » : écrire avec la lumière."),
    EtymologyEntry("géographie", "Du grec gè, « terre », et graphein, « décrire » : décrire la terre."),
    EtymologyEntry("démocratie", "Du grec dèmos, « peuple », et kratos, « pouvoir » : le pouvoir du peuple."),
    EtymologyEntry("philosophie", "Du grec philein, « aimer », et sophia, « sagesse » : l'amour de la sagesse."),
    EtymologyEntry("théâtre", "Du grec theatron, « lieu où l'on regarde »."),
    EtymologyEntry("musique", "Du grec mousikè, l'art des Muses, divinités des arts."),
    EtymologyEntry("bibliothèque", "Du grec biblion, « livre », et thèkè, « dépôt, rangement »."),
    EtymologyEntry("fenêtre", "Du latin fenestra, qui désignait déjà une ouverture dans un mur."),
    EtymologyEntry("merci", "Du latin merces, « récompense, grâce », devenu formule de remerciement."),
    EtymologyEntry("café", "De l'arabe qahwa, passé par le turc kahve avant d'arriver en français."),
    EtymologyEntry("chocolat", "Du nahuatl xocolatl, passé par l'espagnol chocolate."),
    EtymologyEntry("tomate", "Du nahuatl tomatl, passé par l'espagnol tomate."),
    EtymologyEntry("orange", "De l'arabe nârandj, passé par l'espagnol et le provençal ; le n initial a disparu en français."),
    EtymologyEntry("sucre", "Du sanskrit sarkara, passé par le persan et l'arabe sukkar."),
    EtymologyEntry("robot", "Du tchèque robota, « travail forcé », popularisé par une pièce de théâtre tchèque de 1920."),
    EtymologyEntry("piano", "Abréviation de l'italien pianoforte, « doux-fort », car l'instrument peut jouer doucement ou fort."),
    EtymologyEntry("salaire", "Du latin salarium, somme liée au sel, denrée précieuse dans l'Antiquité romaine.")
)

fun etymologyFor(word: WordEntry): EtymologyEntry? =
    ETYMOLOGIES.firstOrNull { normalize(it.word) == word.key }
