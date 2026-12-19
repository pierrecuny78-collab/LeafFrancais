package com.leafvibe.leaffrancais

/**
 * Dictionnaire intégré de LeafFrançais, hors ligne.
 * Définitions et exemples rédigés spécialement pour l'application :
 * aucun dictionnaire commercial n'a été copié.
 *
 * Format d'une ligne : mot|nature|catégorie|définition|exemple|synonymes|antonymes
 * Les trois derniers champs peuvent être vides.
 */
private val RAW = """
bienveillance|nom féminin|Traits de caractère|Disposition à vouloir le bien des autres et à agir avec attention.|Elle écoute chacun avec bienveillance.|bonté, douceur|malveillance
persévérance|nom féminin|Traits de caractère|Volonté de poursuivre un effort malgré les difficultés.|Sa persévérance a fini par payer.|ténacité, constance|abandon
ténacité|nom féminin|Traits de caractère|Fermeté à poursuivre un objectif malgré les obstacles.|Il s'entraîne avec ténacité chaque matin.|persévérance, obstination|renoncement
résilience|nom féminin|Traits de caractère|Capacité à se reconstruire après une épreuve.|Après l'échec, sa résilience l'a aidée à repartir.|force, rebond|fragilité
serein|adjectif|Traits de caractère|Calme et paisible, sans agitation.|Il reste serein avant l'examen.|calme, tranquille|agité, anxieux
honnête|adjectif|Traits de caractère|Qui dit la vérité et agit sans tromper.|Un ami honnête ose dire ce qui ne va pas.|sincère, loyal|menteur, malhonnête
généreux|adjectif|Traits de caractère|Qui donne volontiers de son temps ou de ses biens.|Elle est généreuse avec ses voisins.|donneur, large|avare, égoïste
patient|adjectif|Traits de caractère|Qui sait attendre sans s'énerver.|Sois patient, le résultat viendra.|calme, endurant|impatient
courageux|adjectif|Traits de caractère|Qui affronte le danger ou la difficulté sans fuir.|Il a été courageux de recommencer.|brave, vaillant|peureux, lâche
prudent|adjectif|Traits de caractère|Qui réfléchit avant d'agir pour éviter les risques.|Un conducteur prudent ralentit sous la pluie.|avisé, précautionneux|imprudent, téméraire
curieux|adjectif|Traits de caractère|Qui aime découvrir et comprendre des choses nouvelles.|Les enfants curieux posent mille questions.|intéressé, éveillé|indifférent
modeste|adjectif|Traits de caractère|Qui ne cherche pas à se mettre en avant.|Malgré son talent, il reste modeste.|humble, discret|vantard, orgueilleux
fidèle|adjectif|Traits de caractère|Qui reste attaché à une personne ou à une parole donnée.|Un chien fidèle attend son maître.|loyal, constant|infidèle
doux|adjectif|Traits de caractère|Calme et agréable dans sa manière d'être.|Sa voix douce rassure le bébé.|tendre, paisible|brutal, dur
strict|adjectif|Traits de caractère|Qui exige le respect exact des règles.|Un professeur strict mais juste.|sévère, rigoureux|laxiste
timide|adjectif|Traits de caractère|Qui ose difficilement parler ou se montrer en public.|Timide, il parle à voix basse.|réservé, effacé|audacieux, expansif
audacieux|adjectif|Traits de caractère|Qui ose entreprendre des choses risquées ou nouvelles.|Un plan audacieux mais réfléchi.|osé, hardi|timide, prudent
jaloux|adjectif|Traits de caractère|Qui craint de perdre l'affection ou l'avantage qu'il possède.|Il est jaloux de la réussite de son frère.|envieux|confiant
orgueilleux|adjectif|Traits de caractère|Qui se croit supérieur aux autres.|Trop orgueilleux pour demander de l'aide.|fier, hautain|modeste, humble
ponctuel|adjectif|Traits de caractère|Qui arrive à l'heure prévue.|Elle est toujours ponctuelle au rendez-vous.|exact, à l'heure|en retard
ordonné|adjectif|Traits de caractère|Qui aime que chaque chose soit à sa place.|Un bureau ordonné aide à réfléchir.|organisé, rangé|désordonné
distrait|adjectif|Traits de caractère|Qui ne fait pas attention à ce qui se passe autour de lui.|Distrait, il a oublié ses clés.|inattentif, étourdi|attentif, concentré
sensible|adjectif|Traits de caractère|Qui ressent fortement les émotions et les impressions.|Une personne sensible pleure devant un beau film.|émotif, délicat|insensible, froid
optimiste|adjectif|Traits de caractère|Qui voit le bon côté des choses et espère le meilleur.|Optimiste, elle croit que tout ira bien.|confiant, positif|pessimiste
pessimiste|adjectif|Traits de caractère|Qui s'attend plutôt au pire.|Pessimiste, il prévoit toujours un problème.|négatif, sombre|optimiste
loyal|adjectif|Traits de caractère|Qui respecte ses engagements et ne trahit pas.|Un allié loyal dans les moments difficiles.|fidèle, honnête|déloyal, traître
sincère|adjectif|Traits de caractère|Qui exprime vraiment ce qu'il pense ou ressent.|Son sourire sincère fait plaisir.|franc, authentique|hypocrite
hypocrite|adjectif|Traits de caractère|Qui fait semblant d'avoir des sentiments qu'il n'a pas.|Un compliment hypocrite sonne faux.|faux, sournois|sincère
paresseux|adjectif|Traits de caractère|Qui évite l'effort et le travail.|Le chat paresseux dort toute la journée.|fainéant, indolent|travailleur, actif
travailleur|adjectif|Traits de caractère|Qui aime travailler et fournit beaucoup d'efforts.|Une élève travailleuse et régulière.|assidu, laborieux|paresseux
créatif|adjectif|Traits de caractère|Qui invente facilement des idées ou des œuvres nouvelles.|Un esprit créatif trouve toujours une solution.|inventif, imaginatif|banal
rigoureux|adjectif|Traits de caractère|Qui applique les règles avec précision et fermeté.|Un contrôle rigoureux des comptes.|strict, précis|négligent
négligent|adjectif|Traits de caractère|Qui ne prend pas assez soin de ce qu'il doit faire.|Négligent, il a laissé la porte ouverte.|insouciant, distrait|soigneux, rigoureux
soigneux|adjectif|Traits de caractère|Qui fait les choses avec attention et propreté.|Un travail soigneux, sans ratures.|méticuleux, appliqué|négligent
méticuleux|adjectif|Traits de caractère|Qui prête attention aux moindres détails.|Méticuleux, il vérifie chaque chiffre.|minutieux, précis|approximatif
bavard|adjectif|Traits de caractère|Qui parle beaucoup.|Un voisin bavard raconte toute sa journée.|loquace|silencieux, taciturne
taciturne|adjectif|Traits de caractère|Qui parle très peu.|Taciturne, il écoute plus qu'il ne parle.|silencieux, réservé|bavard
joyeux|adjectif|Traits de caractère|Qui éprouve et montre de la joie.|Un enfant joyeux rit aux éclats.|gai, heureux|triste, morose
morose|adjectif|Traits de caractère|Triste et sans entrain, d'humeur sombre.|Le temps gris le rend morose.|maussade, abattu|joyeux, gai
indépendant|adjectif|Traits de caractère|Qui aime décider et agir par lui-même.|Indépendante, elle voyage seule.|autonome, libre|dépendant
autonome|adjectif|Traits de caractère|Capable de se débrouiller seul.|Un enfant autonome s'habille tout seul.|indépendant|dépendant
responsable|adjectif|Traits de caractère|Qui assume ses actes et leurs conséquences.|Responsable, elle reconnaît son erreur.|sérieux, fiable|irresponsable
fiable|adjectif|Traits de caractère|En qui l'on peut avoir confiance.|Un ami fiable tient toujours parole.|sûr, sérieux|peu fiable
ambitieux|adjectif|Traits de caractère|Qui veut réussir et atteindre de grands objectifs.|Ambitieux, il vise le sommet.|déterminé|sans ambition
déterminé|adjectif|Traits de caractère|Qui a pris une décision ferme et s'y tient.|Déterminée, elle ne lâchera rien.|résolu, décidé|hésitant
hésitant|adjectif|Traits de caractère|Qui a du mal à se décider.|Hésitant entre deux choix, il réfléchit.|indécis|déterminé, sûr
joie|nom féminin|Émotions|Émotion agréable que l'on ressent quand quelque chose nous rend heureux.|Quelle joie de te revoir !|bonheur, gaieté|tristesse
tristesse|nom féminin|Émotions|Émotion douloureuse causée par une perte ou une déception.|Une grande tristesse l'a envahi.|chagrin, peine|joie
colère|nom féminin|Émotions|Émotion vive contre quelqu'un ou quelque chose qui nous contrarie.|Sa colère est vite retombée.|fureur, irritation|calme, apaisement
peur|nom féminin|Émotions|Émotion que l'on ressent face à un danger réel ou imaginé.|Il a peur du noir.|crainte, frayeur|courage, assurance
surprise|nom féminin|Émotions|Émotion provoquée par quelque chose d'inattendu.|Quelle belle surprise !|étonnement|habitude
dégoût|nom masculin|Émotions|Répulsion forte pour quelque chose de désagréable.|L'odeur lui inspire du dégoût.|répulsion, aversion|attirance
honte|nom féminin|Émotions|Sentiment gênant d'avoir mal agi ou d'être jugé.|Il a honte de son mensonge.|gêne, embarras|fierté
fierté|nom féminin|Émotions|Satisfaction de soi ou de quelqu'un qu'on aime.|Elle regarde son fils avec fierté.|orgueil, satisfaction|honte
amour|nom masculin|Émotions|Sentiment profond d'attachement et d'affection pour quelqu'un.|L'amour d'une mère pour son enfant.|affection, tendresse|haine
haine|nom féminin|Émotions|Sentiment violent de rejet et d'hostilité envers quelqu'un.|La haine détruit celui qui la porte.|aversion, hostilité|amour
espoir|nom masculin|Émotions|Attente confiante d'un avenir meilleur.|Il garde espoir malgré tout.|espérance, confiance|désespoir
désespoir|nom masculin|Émotions|Perte totale d'espoir, grande tristesse.|Un cri de désespoir dans la nuit.|détresse|espoir
angoisse|nom féminin|Émotions|Inquiétude profonde et oppressante sans cause précise.|L'angoisse l'empêche de dormir.|anxiété, inquiétude|sérénité
sérénité|nom féminin|Émotions|Calme profond de l'esprit, sans trouble.|Elle médite en toute sérénité.|paix, tranquillité|angoisse, agitation
enthousiasme|nom masculin|Émotions|Élan joyeux et passionné pour quelque chose.|Il parle de son projet avec enthousiasme.|ardeur, élan|indifférence, ennui
ennui|nom masculin|Émotions|Sentiment de lassitude quand rien n'intéresse.|L'ennui des longues journées de pluie.|lassitude, monotonie|enthousiasme, amusement
gratitude|nom féminin|Émotions|Reconnaissance pour un bienfait reçu.|Je te dois une grande gratitude.|reconnaissance|ingratitude
jalousie|nom féminin|Émotions|Crainte de perdre l'affection de quelqu'un au profit d'un autre.|La jalousie empoisonne leur relation.|envie|confiance
envie|nom féminin|Émotions|Désir de posséder ce qu'un autre a, ou souhait de faire quelque chose.|J'ai envie de voyager.|désir, souhait|indifférence
nostalgie|nom féminin|Émotions|Tristesse douce en pensant à un passé heureux.|La nostalgie de son enfance le saisit.|regret, mélancolie||
mélancolie|nom féminin|Émotions|Tristesse vague et rêveuse, sans cause nette.|Une douce mélancolie d'automne.|nostalgie, vague à l'âme|gaieté
euphorie|nom féminin|Émotions|Joie intense et débordante.|L'euphorie de la victoire.|ivresse, exaltation|abattement
soulagement|nom masculin|Émotions|Sentiment de détente quand une inquiétude disparaît.|Quel soulagement d'avoir réussi !|apaisement|inquiétude
déception|nom féminin|Émotions|Tristesse quand ce qu'on espérait n'arrive pas.|Une grande déception après le résultat.|désillusion|satisfaction
satisfaction|nom féminin|Émotions|Contentement d'avoir obtenu ce qu'on souhaitait.|La satisfaction du travail bien fait.|contentement, plaisir|déception
admiration|nom féminin|Émotions|Sentiment d'émerveillement devant la beauté ou le talent.|Il a une grande admiration pour elle.|émerveillement, respect|mépris
mépris|nom masculin|Émotions|Sentiment de dédain envers quelqu'un jugé indigne.|Il le regarde avec mépris.|dédain, dégoût|admiration, respect
compassion|nom féminin|Émotions|Sentiment qui pousse à partager la souffrance des autres.|Elle aide les autres avec compassion.|pitié, empathie|indifférence, dureté
empathie|nom féminin|Émotions|Capacité à comprendre ce que ressent une autre personne.|L'empathie aide à bien écouter.|compréhension|indifférence
tendresse|nom féminin|Émotions|Affection douce et délicate.|Un geste plein de tendresse.|douceur, affection|dureté, froideur
affection|nom féminin|Émotions|Attachement tendre pour quelqu'un.|Il a beaucoup d'affection pour sa sœur.|tendresse, attachement|indifférence
solitude|nom féminin|Émotions|État d'une personne seule, parfois ressenti comme un manque.|La solitude lui pèse le soir.|isolement|compagnie
confiance|nom féminin|Émotions|Sentiment de sécurité envers quelqu'un ou en soi-même.|J'ai confiance en toi.|assurance, foi|méfiance
méfiance|nom féminin|Émotions|Prudence envers quelqu'un dont on doute.|Il observe l'inconnu avec méfiance.|doute, suspicion|confiance
courage|nom masculin|Émotions|Force morale pour affronter le danger ou la difficulté.|Le courage de dire la vérité.|bravoure, vaillance|peur, lâcheté
calme|nom masculin|Émotions|État paisible, sans agitation ni bruit.|Le calme du matin avant le réveil.|tranquillité, paix|agitation, bruit
stress|nom masculin|Émotions|Tension nerveuse causée par la pression ou les soucis.|Le stress des examens.|tension, pression|détente
détente|nom féminin|Émotions|Relâchement du corps et de l'esprit après un effort.|Un moment de détente bien mérité.|relaxation, repos|stress, tension
émerveillement|nom masculin|Émotions|Admiration joyeuse devant quelque chose de beau.|L'émerveillement des enfants devant la neige.|admiration, enchantement|indifférence
frustration|nom féminin|Émotions|Déception de ne pas obtenir ce qu'on désirait.|La frustration de perdre de peu.|déception|satisfaction
""".trimIndent()

private val RAW2 = """
aimer|verbe|Verbes|Éprouver de l'affection ou du plaisir pour quelqu'un ou quelque chose.|J'aime lire le soir.|adorer, apprécier|détester
adorer|verbe|Verbes|Aimer énormément.|Elle adore le chocolat.|aimer, raffoler de|détester
détester|verbe|Verbes|Ne pas supporter du tout.|Il déteste attendre.|haïr, abhorrer|adorer
apprendre|verbe|Verbes|Acquérir des connaissances ou un savoir-faire.|Apprendre une langue demande du temps.|étudier, découvrir|oublier
enseigner|verbe|Verbes|Transmettre des connaissances à quelqu'un.|Elle enseigne le français aux enfants.|apprendre, instruire||
comprendre|verbe|Verbes|Saisir le sens de quelque chose.|Je comprends ton idée.|saisir, réaliser||
expliquer|verbe|Verbes|Rendre quelque chose clair pour quelqu'un.|Peux-tu m'expliquer la règle ?|clarifier, montrer||
écouter|verbe|Verbes|Prêter attention à ce que l'on entend.|Écoute bien la consigne.|entendre, prêter l'oreille|ignorer
regarder|verbe|Verbes|Diriger les yeux vers quelque chose.|Regarde ce beau coucher de soleil.|observer, contempler||
observer|verbe|Verbes|Regarder attentivement pour étudier ou remarquer.|Observer les oiseaux au printemps.|examiner, scruter||
créer|verbe|Verbes|Faire exister quelque chose de nouveau.|Créer une application de toutes pièces.|inventer, concevoir|détruire
inventer|verbe|Verbes|Imaginer et réaliser quelque chose qui n'existait pas.|Inventer une machine utile.|créer, imaginer||
construire|verbe|Verbes|Assembler des éléments pour former un ensemble.|Construire une maison en bois.|bâtir, édifier|démolir
détruire|verbe|Verbes|Mettre en ruine, faire disparaître.|La tempête a détruit le toit.|démolir, ruiner|construire
partager|verbe|Verbes|Donner une partie de ce qu'on a, ou vivre quelque chose ensemble.|Partager un repas entre amis.|donner, répartir|garder pour soi
aider|verbe|Verbes|Apporter son soutien à quelqu'un.|Aider un voisin à porter ses courses.|secourir, assister|abandonner
protéger|verbe|Verbes|Mettre à l'abri d'un danger.|Protéger les enfants du soleil.|défendre, abriter|exposer, menacer
défendre|verbe|Verbes|Protéger contre une attaque ou soutenir une cause.|Défendre ses idées avec calme.|protéger, soutenir|attaquer
attaquer|verbe|Verbes|Se lancer contre quelqu'un ou quelque chose.|Le chat attaque la pelote de laine.|assaillir|défendre
voyager|verbe|Verbes|Se déplacer loin de chez soi pour découvrir d'autres lieux.|Voyager en train à travers le pays.|partir, parcourir||
découvrir|verbe|Verbes|Trouver ou connaître quelque chose de nouveau.|Découvrir un village caché.|trouver, explorer|ignorer
explorer|verbe|Verbes|Parcourir un lieu inconnu pour le connaître.|Explorer une grotte avec une lampe.|découvrir, visiter||
rêver|verbe|Verbes|Voir des images pendant le sommeil, ou imaginer un avenir souhaité.|Je rêve de voler.|imaginer, songer||
imaginer|verbe|Verbes|Se représenter quelque chose dans son esprit.|Imagine une ville sous la mer.|inventer, concevoir||
penser|verbe|Verbes|Réfléchir, avoir des idées dans l'esprit.|Je pense à toi souvent.|réfléchir, songer||
réfléchir|verbe|Verbes|Penser longuement et sérieusement à quelque chose.|Réfléchis avant de répondre.|méditer, considérer|agir sans réfléchir
décider|verbe|Verbes|Choisir après réflexion.|Décider de partir demain.|choisir, trancher|hésiter
choisir|verbe|Verbes|Prendre une option parmi plusieurs.|Choisir un livre dans la bibliothèque.|sélectionner, opter pour|subir
commencer|verbe|Verbes|Faire le premier pas d'une action.|Commencer un nouveau projet.|débuter, entamer|terminer, finir
terminer|verbe|Verbes|Arriver à la fin de quelque chose.|Terminer ses devoirs avant le repas.|finir, achever|commencer
continuer|verbe|Verbes|Poursuivre sans s'arrêter.|Continuer malgré la fatigue.|poursuivre, persévérer|arrêter, abandonner
arrêter|verbe|Verbes|Cesser ou faire cesser un mouvement ou une action.|Arrêter la voiture au feu rouge.|stopper, interrompre|continuer
réussir|verbe|Verbes|Obtenir le résultat souhaité.|Réussir son examen du premier coup.|triompher, parvenir|échouer, rater
échouer|verbe|Verbes|Ne pas obtenir le résultat souhaité.|Échouer n'est pas une fin, c'est une leçon.|rater, manquer|réussir
essayer|verbe|Verbes|Tenter de faire quelque chose.|Essaie encore, tu vas y arriver.|tenter, s'efforcer|renoncer
oser|verbe|Verbes|Avoir le courage de faire quelque chose.|Oser parler en public.|s'enhardir|ne pas oser
espérer|verbe|Verbes|Attendre avec confiance quelque chose de bon.|Espérer un avenir meilleur.|souhaiter, compter sur|désespérer
souhaiter|verbe|Verbes|Désirer que quelque chose arrive.|Je te souhaite de réussir.|désirer, vouloir||
vouloir|verbe|Verbes|Avoir la volonté ou le désir de quelque chose.|Je veux apprendre le piano.|désirer, souhaiter|refuser
pouvoir|verbe|Verbes|Avoir la capacité ou la permission de faire quelque chose.|Tu peux y arriver.|être capable de||
devoir|verbe|Verbes|Être obligé de faire quelque chose.|Je dois finir ce travail.|falloir, être obligé||
travailler|verbe|Verbes|Fournir un effort pour produire ou accomplir quelque chose.|Travailler sur un projet passionnant.|œuvrer, besogner|se reposer
se reposer|verbe|Verbes|Cesser l'effort pour récupérer ses forces.|Se reposer après une longue marche.|se détendre, récupérer|travailler
dormir|verbe|Verbes|Être dans l'état de sommeil.|Dormir huit heures par nuit.|se reposer|s'éveiller, veiller
manger|verbe|Verbes|Prendre de la nourriture.|Manger lentement et avec plaisir.|se nourrir, déjeuner|jeûner
boire|verbe|Verbes|Avaler un liquide.|Boire un verre d'eau fraîche.|se désaltérer||
courir|verbe|Verbes|Se déplacer vite en avançant par bonds.|Courir dans le parc le matin.|sprint, galoper|marcher lentement
marcher|verbe|Verbes|Se déplacer à pied, ou fonctionner pour une machine.|Marcher jusqu'au village.|avancer, se promener||
nager|verbe|Verbes|Se déplacer dans l'eau avec le corps.|Nager dans la mer en été.|plonger, barboter||
danser|verbe|Verbes|Bouger le corps en rythme avec la musique.|Danser sous les étoiles.|tourbillonner||
chanter|verbe|Verbes|Produire des sons musicaux avec la voix.|Chanter une berceuse à l'enfant.|fredonner, entonner||
rire|verbe|Verbes|Exprimer la gaieté par des sons et le visage.|Rire aux éclats devant un film drôle.|s'esclaffer|pleurer
pleurer|verbe|Verbes|Verser des larmes sous l'effet d'une émotion.|Pleurer de joie en retrouvant un ami.|sangloter|rire
sourire|verbe|Verbes|Avoir un léger mouvement des lèvres qui montre la joie.|Sourire à un inconnu peut changer sa journée.|s'épanouir|faire la grimace
parler|verbe|Verbes|Exprimer sa pensée avec des mots.|Parler doucement pour ne pas réveiller le bébé.|dire, discuter|se taire
écouter attentivement|expression verbale|Verbes|Écouter avec toute son attention, sans interrompre.|Écouter attentivement avant de répondre.|prêter l'oreille||
écrire|verbe|Verbes|Tracer des signes pour former des mots et des phrases.|Écrire une lettre à un ami.|rédiger, noter|lire
lire|verbe|Verbes|Parcourir un texte pour en comprendre le sens.|Lire un roman avant de dormir.|parcourir, déchiffrer|écrire
compter|verbe|Verbes|Calculer un nombre, ou avoir de l'importance.|Compter jusqu'à cent.|calculer, dénombrer||
mesurer|verbe|Verbes|Déterminer la taille, la longueur ou la quantité de quelque chose.|Mesurer la pièce avant d'acheter le meuble.|évaluer, jauger||
peser|verbe|Verbes|Mesurer le poids de quelque chose.|Peser les ingrédients de la recette.|soupeser||
grand|adjectif|Adjectifs|De taille importante.|Un grand arbre au milieu du jardin.|immense, vaste|petit
petit|adjectif|Adjectifs|De faible taille.|Un petit chaton tout doux.|minuscule, menu|grand, immense
immense|adjectif|Adjectifs|Extrêmement grand.|Un immense océan à perte de vue.|gigantesque, énorme|minuscule
minuscule|adjectif|Adjectifs|Extrêmement petit.|Une minuscule fourmi sur la feuille.|tout petit|immense
beau|adjectif|Adjectifs|Qui plaît aux yeux ou à l'esprit par son harmonie.|Un beau paysage de montagne.|joli, magnifique|laid
magnifique|adjectif|Adjectifs|Très beau, qui impressionne.|Un magnifique coucher de soleil.|splendide, superbe|affreux
rapide|adjectif|Adjectifs|Qui va vite.|Un train rapide traverse le pays.|véloce, prompt|lent
lent|adjectif|Adjectifs|Qui va doucement, sans vitesse.|Une tortue lente mais régulière.|paisible, traînant|rapide
fort|adjectif|Adjectifs|Qui a beaucoup de force ou d'intensité.|Un vent fort secoue les arbres.|puissant, vigoureux|faible
faible|adjectif|Adjectifs|Qui manque de force.|Une lumière faible dans le couloir.|fragile, léger|fort, puissant
léger|adjectif|Adjectifs|Qui pèse peu, ou qui est peu important.|Un sac léger à porter.|aérien|lourd, grave
lourd|adjectif|Adjectifs|Qui pèse beaucoup.|Une valise lourde à soulever.|pesant|léger
chaud|adjectif|Adjectifs|Qui a une température élevée.|Un chocolat chaud en hiver.|brûlant, tiède|froid, glacé
froid|adjectif|Adjectifs|Qui a une température basse.|Un vent froid venu du nord.|glacé, frais|chaud
nouveau|adjectif|Adjectifs|Qui vient d'apparaître ou d'être fait.|Un nouveau départ plein d'espoir.|récent, inédit|ancien, vieux
ancien|adjectif|Adjectifs|Qui existe depuis longtemps ou qui n'est plus actuel.|Un ancien château sur la colline.|vieux, antique|nouveau, récent
jeune|adjectif|Adjectifs|Qui est au début de sa vie.|Un jeune arbre vient d'être planté.|adolescent|vieux, âgé
vieux|adjectif|Adjectifs|Qui a un âge avancé ou existe depuis longtemps.|Un vieux livre aux pages jaunies.|ancien, âgé|jeune, neuf
facile|adjectif|Adjectifs|Qui se fait sans difficulté.|Un exercice facile pour commencer.|simple, aisé|difficile, compliqué
difficile|adjectif|Adjectifs|Qui demande beaucoup d'effort ou de réflexion.|Un problème difficile à résoudre.|compliqué, ardu|facile, simple
simple|adjectif|Adjectifs|Sans complication, facile à comprendre.|Une explication simple et claire.|clair, sobre|compliqué
compliqué|adjectif|Adjectifs|Difficile à comprendre ou à faire à cause de nombreux éléments.|Un mécanisme compliqué.|complexe|simple
clair|adjectif|Adjectifs|Bien éclairé, ou facile à comprendre.|Une eau claire comme du cristal.|limpide, lumineux|sombre, obscur
sombre|adjectif|Adjectifs|Qui manque de lumière.|Une forêt sombre et silencieuse.|obscur, ténébreux|clair, lumineux
propre|adjectif|Adjectifs|Sans saleté, ou qui appartient à quelqu'un.|Une cuisine propre et rangée.|net, impeccable|sale
sale|adjectif|Adjectifs|Couvert de saleté.|Des chaussures sales après la boue.|crasseux|propre
plein|adjectif|Adjectifs|Rempli jusqu'au bord.|Un verre plein d'eau.|rempli, comble|vide
vide|adjectif|Adjectifs|Qui ne contient rien.|Une bouteille vide à recycler.|creux|plein
ouvert|adjectif|Adjectifs|Qui n'est pas fermé, accessible.|La porte est ouverte, entre !|béant|fermé
fermé|adjectif|Adjectifs|Qui est clos, inaccessible.|Le magasin est fermé le dimanche.|clos|ouvert
libre|adjectif|Adjectifs|Qui peut agir sans contrainte.|Un oiseau libre dans le ciel.|indépendant, disponible|prisonnier, occupé
occupé|adjectif|Adjectifs|Qui est en train de faire quelque chose, ou déjà pris.|Je suis occupé jusqu'à midi.|affairé, pris|libre, disponible
heureux|adjectif|Adjectifs|Qui éprouve du bonheur.|Heureux de te voir enfin.|joyeux, content|malheureux, triste
triste|adjectif|Adjectifs|Qui éprouve de la tristesse.|Un film triste qui fait pleurer.|mélancolique|joyeux, gai
fatigué|adjectif|Adjectifs|Qui a besoin de repos après un effort.|Fatigué après la longue journée.|épuisé, las|reposé, en forme
épuisé|adjectif|Adjectifs|Extrêmement fatigué, sans forces.|Épuisé après le marathon.|exténué|en pleine forme
malade|adjectif|Adjectifs|Dont la santé est atteinte.|Malade, il reste au lit.|souffrant|en bonne santé
prêt|adjectif|Adjectifs|Préparé et disposé à faire quelque chose.|Je suis prêt à partir.|disposé, préparé|pas prêt
sûr|adjectif|Adjectifs|Certain, ou qui ne présente pas de danger.|Un chemin sûr dans la forêt.|certain, sécurisé|incertain, dangereux
dangereux|adjectif|Adjectifs|Qui présente un risque.|Un virage dangereux sous la pluie.|risqué, périlleux|sûr, sans danger
important|adjectif|Adjectifs|Qui compte beaucoup, qui a de la valeur.|Un rendez-vous important demain.|essentiel, majeur|insignifiant
essentiel|adjectif|Adjectifs|Indispensable, dont on ne peut pas se passer.|L'eau est essentielle à la vie.|vital, indispensable|superflu
superflu|adjectif|Adjectifs|Qui n'est pas nécessaire.|Éviter les dépenses superflues.|inutile, excessif|essentiel, nécessaire
rare|adjectif|Adjectifs|Qui se trouve ou arrive peu souvent.|Un oiseau rare dans la région.|exceptionnel, inhabituel|fréquent, commun
commun|adjectif|Adjectifs|Fréquent, partagé par beaucoup.|Un prénom commun dans le pays.|ordinaire, habituel|rare, exceptionnel
étrange|adjectif|Adjectifs|Qui surprend par son caractère inhabituel.|Un bruit étrange dans la nuit.|bizarre, curieux|normal, habituel
normal|adjectif|Adjectifs|Conforme à l'habitude, sans rien d'inhabituel.|C'est normal d'être fatigué le soir.|habituel, ordinaire|étrange, anormal
""".trimIndent()

private val RAW3 = """
arbre|nom masculin|Nature|Grande plante avec un tronc, des branches et des feuilles.|Un vieil arbre ombrage la cour.|chêne, pin (exemples)||
forêt|nom féminin|Nature|Grande étendue couverte d'arbres.|La forêt sent la mousse et la pluie.|bois, sylve|clairière, désert
rivière|nom féminin|Nature|Cours d'eau qui coule vers un fleuve ou la mer.|La rivière serpente entre les collines.|ruisseau, fleuve||
montagne|nom féminin|Nature|Grande élévation de terrain aux pentes raides.|La montagne se couvre de neige.|sommet, pic|plaine, vallée
vallée|nom féminin|Nature|Espace creux entre des montagnes ou des collines, souvent avec une rivière.|Un village au fond de la vallée.|vallon|montagne, plateau
océan|nom masculin|Nature|Immense étendue d'eau salée entre les continents.|L'océan gronde au loin.|mer, large|terre ferme
plage|nom féminin|Nature|Bord de mer couvert de sable ou de galets.|Marcher pieds nus sur la plage.|rivage, grève||
désert|nom masculin|Nature|Région très sèche où il pleut rarement.|Le désert de sable s'étend à perte de vue.|erg, dune|oasis, forêt
oasis|nom féminin|Nature|Endroit verdoyant avec de l'eau au milieu du désert.|Une oasis de palmiers et d'eau fraîche.|source, palmeraie|désert
île|nom féminin|Nature|Terre entourée d'eau de tous côtés.|Une petite île au milieu du lac.|îlot, archipel|continent
lac|nom masculin|Nature|Grande étendue d'eau douce entourée de terres.|Le lac reflète les montagnes.|étang, plan d'eau||
cascade|nom féminin|Nature|Chute d'eau qui tombe d'une hauteur.|La cascade éclabousse les rochers.|chute d'eau||
nuage|nom masculin|Nature|Masse de gouttelettes d'eau en suspension dans le ciel.|Un nuage blanc traverse le ciel.|brume, cumulus|ciel dégagé
pluie|nom féminin|Nature|Eau qui tombe des nuages en gouttes.|La pluie tambourine sur le toit.|averse, ondée|sécheresse
neige|nom féminin|Nature|Eau gelée qui tombe en flocons blancs.|La neige recouvre les toits.|flocons, poudreuse||
vent|nom masculin|Nature|Air en mouvement.|Le vent fait danser les feuilles.|brise, rafale, tempête|calme plat
tempête|nom féminin|Nature|Vent violent accompagné souvent de pluie ou d'orage.|La tempête a renversé des arbres.|ouragan, bourrasque|accalmie
orage|nom masculin|Nature|Perturbation du ciel avec éclairs, tonnerre et pluie.|L'orage gronde au-dessus des champs.|tonnerre, foudre|beau temps
éclair|nom masculin|Nature|Lumière brève et intense pendant un orage.|Un éclair déchire le ciel noir.|foudre||
arc-en-ciel|nom masculin|Nature|Arc coloré qui apparaît dans le ciel quand le soleil brille sur la pluie.|Un arc-en-ciel après l'averse.|||
soleil|nom masculin|Nature|Étoile qui éclaire et réchauffe la Terre.|Le soleil se lève sur la plaine.|astre du jour|lune
lune|nom féminin|Nature|Satellite naturel de la Terre, visible surtout la nuit.|La lune éclaire le chemin.|astre de la nuit|soleil
étoile|nom féminin|Nature|Point lumineux dans le ciel nocturne, astre lointain.|Compter les étoiles en été.|astre||
saison|nom féminin|Nature|Période de l'année : printemps, été, automne ou hiver.|Chaque saison a ses couleurs.|||
printemps|nom masculin|Nature|Saison du renouveau, après l'hiver, où les fleurs reviennent.|Au printemps, les bourgeons s'ouvrent.|renouveau|automne
été|nom masculin|Nature|Saison chaude de l'année, entre printemps et automne.|L'été des longues soirées.|belle saison|hiver
automne|nom masculin|Nature|Saison où les feuilles tombent, entre été et hiver.|L'automne roussit les forêts.|arrière-saison|printemps
hiver|nom masculin|Nature|Saison froide de l'année.|L'hiver des nuits longues et du feu de bois.|saison froide|été
fleur|nom féminin|Nature|Partie colorée et souvent parfumée d'une plante.|Une fleur rouge dans le jardin.|corolle, bouton||
feuille|nom féminin|Nature|Partie plate et verte d'une plante, ou page de papier.|Une feuille tombe de l'arbre.|feuillage||
graine|nom féminin|Nature|Petite partie d'une plante qui peut donner une nouvelle plante.|Planter une graine et la voir grandir.|semence, pépin||
racine|nom féminin|Nature|Partie d'une plante sous terre qui la nourrit et la tient.|Les racines plongent profondément.|radicelle|branche, cime
branche|nom féminin|Nature|Partie d'un arbre qui part du tronc et porte les feuilles.|Un oiseau se pose sur la branche.|rameau|racine, tronc
oiseau|nom masculin|Nature|Animal à plumes, avec un bec et des ailes.|L'oiseau chante à l'aube.|volatile||
poisson|nom masculin|Nature|Animal qui vit dans l'eau et respire par des branchies.|Un poisson argenté dans la rivière.|||
papillon|nom masculin|Nature|Insecte aux grandes ailes colorées, issu d'une chenille.|Un papillon se pose sur la fleur.|||
abeille|nom féminin|Nature|Insecte qui butine les fleurs et produit du miel.|L'abeille visite chaque fleur.|butineuse||
loup|nom masculin|Nature|Animal sauvage proche du chien, vivant souvent en meute.|Le loup hurle à la lune.|||
renard|nom masculin|Nature|Animal sauvage au pelage roux, réputé rusé.|Le renard traverse le champ à l'aube.|goupil||
ours|nom masculin|Nature|Grand mammifère puissant, souvent omnivore.|L'ours dort tout l'hiver.|||
cerf|nom masculin|Nature|Grand animal de la forêt, le mâle porte des bois.|Le cerf brame en automne.|biche (femelle)||
grenouille|nom féminin|Nature|Petit animal qui vit près de l'eau et coasse.|La grenouille saute dans la mare.|rainette||
tortue|nom féminin|Nature|Animal lent protégé par une carapace.|La tortue avance sans se presser.|||
pierre|nom féminin|Nature|Morceau de roche dur et solide.|Jeter une pierre dans l'eau.|caillou, rocher||
sable|nom masculin|Nature|Grains très fins de roche, sur les plages et dans les déserts.|Le sable chaud sous les pieds.|||
ciel|nom masculin|Nature|Espace au-dessus de nos têtes où brillent soleil et étoiles.|Un ciel bleu sans nuages.|firmament|terre
terre|nom féminin|Nature|Sol que nous foulons, et planète où nous vivons.|La terre nourrit les plantes.|sol, planète|ciel, mer
tête|nom féminin|Corps et santé|Partie supérieure du corps, qui contient le cerveau et le visage.|Il a mal à la tête.|crâne||
cerveau|nom masculin|Corps et santé|Organe de la pensée et de la mémoire, dans la tête.|Le cerveau apprend toute la vie.|encéphale||
cœur|nom masculin|Corps et santé|Organe qui fait circuler le sang, symbole des sentiments.|Le cœur bat plus vite quand on court.|||
poumon|nom masculin|Corps et santé|Organe de la respiration, dans la poitrine.|Respirer à pleins poumons.|||
sang|nom masculin|Corps et santé|Liquide rouge qui circule dans le corps et nourrit les organes.|Le sang transporte l'oxygène.|||
os|nom masculin|Corps et santé|Partie dure du squelette qui soutient le corps.|Un os cassé se ressoude avec le temps.|squelette||
muscle|nom masculin|Corps et santé|Tissu du corps qui se contracte pour produire le mouvement.|Renforcer ses muscles par le sport.|||
peau|nom féminin|Corps et santé|Enveloppe qui recouvre tout le corps.|La peau protège des microbes.|épiderme||
œil|nom masculin|Corps et santé|Organe de la vue.|Un œil vif qui remarque tout.|regard||
oreille|nom féminin|Corps et santé|Organe de l'ouïe, sur les côtés de la tête.|Prêter l'oreille à la musique.|||
nez|nom masculin|Corps et santé|Organe de l'odorat, au milieu du visage.|Le nez sent l'odeur du pain chaud.|||
bouche|nom féminin|Corps et santé|Ouverture du visage pour manger, boire et parler.|Ouvrir la bouche pour bâiller.|||
dent|nom féminin|Corps et santé|Petit os blanc dans la bouche, pour mâcher.|Se brosser les dents matin et soir.|molaire, incisive||
langue|nom féminin|Corps et santé|Organe de la bouche pour goûter et parler ; aussi l'ensemble des mots d'un peuple.|La langue française est riche.|idiome, langage||
main|nom féminin|Corps et santé|Partie du corps au bout du bras, avec cinq doigts.|Tendre la main pour aider.|paume, doigts||
doigt|nom masculin|Corps et santé|Chacune des cinq parties mobiles de la main ou du pied.|Compter sur ses doigts.|pouce, index (exemples)||
bras|nom masculin|Corps et santé|Membre supérieur, de l'épaule à la main.|Porter un enfant dans ses bras.|||
jambe|nom féminin|Corps et santé|Membre inférieur, de la hanche au pied.|Les jambes fatiguées après la marche.|||
pied|nom masculin|Corps et santé|Partie du corps au bout de la jambe, pour marcher.|Marcher pieds nus dans l'herbe.|talon, orteils||
dos|nom masculin|Corps et santé|Partie arrière du corps, de la nuque aux reins.|Un sac porté sur le dos.|échine|ventre, poitrine
ventre|nom masculin|Corps et santé|Partie avant du corps sous la poitrine, contenant l'estomac.|Le ventre gargouille quand on a faim.|abdomen|dos
santé|nom féminin|Corps et santé|État du corps et de l'esprit quand tout fonctionne bien.|La santé est un trésor.|forme, équilibre|maladie
maladie|nom féminin|Corps et santé|Trouble de la santé qui rend malade.|Une maladie qui se soigne bien.|affection, mal|santé, guérison
douleur|nom féminin|Corps et santé|Sensation pénible dans le corps ou l'esprit.|Une douleur au genou après la course.|mal, souffrance|bien-être, soulagement
fièvre|nom féminin|Corps et santé|Température du corps plus élevée que la normale, signe de maladie.|La fièvre monte le soir.|température||
médicament|nom masculin|Corps et santé|Produit qui sert à soigner une maladie.|Prendre son médicament après le repas.|remède, traitement||
guérison|nom féminin|Corps et santé|Retour à la santé après une maladie.|La guérison demande du repos.|rétablissement|rechute
sommeil|nom masculin|Corps et santé|État de repos pendant lequel on dort et on rêve.|Un sommeil profond et réparateur.|repos, sieste|éveil, insomnie
rêve|nom masculin|Corps et santé|Images et histoires vécues pendant le sommeil ; aussi un souhait cher.|Un beau rêve de voyage.|songe, souhait|cauchemar
cauchemar|nom masculin|Corps et santé|Rêve effrayant qui réveille en sursaut.|Un cauchemar d'enfant qui s'oublie vite.|mauvais rêve|beau rêve
énergie|nom féminin|Corps et santé|Force et vitalité pour agir ; aussi puissance qui fait fonctionner les machines.|Plein d'énergie le matin.|vitalité, dynamisme|fatigue, épuisement
respiration|nom féminin|Corps et santé|Action d'inspirer et d'expirer l'air.|Une respiration lente apaise.|souffle||
médecin|nom|Métiers|Personne qui soigne les malades.|Le médecin écoute le cœur du patient.|docteur, praticien|patient
infirmier|nom masculin|Métiers|Personne qui donne les soins aux malades, souvent à l'hôpital.|L'infirmier change le pansement.|soignant||
enseignant|nom masculin|Métiers|Personne qui enseigne dans une école.|Un enseignant patient et clair.|professeur, maître|élève
professeur|nom|Métiers|Personne qui enseigne une matière, au collège, au lycée ou à l'université.|Le professeur de français lit un poème.|enseignant|élève, étudiant
boulanger|nom masculin|Métiers|Personne qui fabrique et vend du pain.|Le boulanger se lève avant l'aube.|||
cuisinier|nom masculin|Métiers|Personne qui prépare les repas, souvent dans un restaurant.|Le cuisinier goûte sa sauce.|chef||
agriculteur|nom masculin|Métiers|Personne qui cultive la terre et élève des animaux.|L'agriculteur sème au printemps.|paysan, cultivateur||
jardinier|nom masculin|Métiers|Personne qui entretient les jardins.|Le jardinier taille les rosiers.|||
pompier|nom masculin|Métiers|Personne qui éteint les incendies et porte secours.|Les pompiers arrivent en quelques minutes.|sapeur-pompier||
policier|nom masculin|Métiers|Personne chargée de faire respecter la loi et de protéger le public.|Le policier règle la circulation.|agent||
facteur|nom masculin|Métiers|Personne qui distribue le courrier.|Le facteur passe chaque matin.|postier||
mécanicien|nom masculin|Métiers|Personne qui répare les machines et les véhicules.|Le mécanicien change les freins.|garagiste||
électricien|nom masculin|Métiers|Personne qui installe et répare les circuits électriques.|L'électricien rétablit le courant.|||
plombier|nom masculin|Métiers|Personne qui installe et répare tuyaux et robinets.|Le plombier répare la fuite.|||
maçon|nom masculin|Métiers|Ouvrier qui construit les murs et les bâtiments.|Le maçon monte le mur brique par brique.|||
charpentier|nom masculin|Métiers|Artisan qui travaille le bois pour les charpentes et les meubles.|Le charpentier assemble les poutres.|menuisier||
menuisier|nom masculin|Métiers|Artisan qui fabrique des meubles et des objets en bois.|Le menuisier ponce la table.|ébéniste||
peintre|nom|Métiers|Artiste qui peint des tableaux, ou ouvrier qui peint les murs.|Le peintre expose ses toiles.|artiste||
musicien|nom masculin|Métiers|Personne qui joue d'un instrument ou compose de la musique.|Un musicien de rue joue du violon.|instrumentiste||
écrivain|nom masculin|Métiers|Personne qui écrit des livres ou des textes.|L'écrivain travaille son roman chaque jour.|auteur, romancier|lecteur
acteur|nom masculin|Métiers|Personne qui joue un rôle au théâtre ou au cinéma.|L'acteur entre en scène.|comédien|spectateur
chanteur|nom masculin|Métiers|Personne qui chante, souvent en public.|Le chanteur salue la foule.|interprète||
sportif|nom masculin|Métiers|Personne qui pratique un sport, parfois comme métier.|Un sportif de haut niveau s'entraîne chaque jour.|athlète||
journaliste|nom|Métiers|Personne qui recueille et publie les informations.|Le journaliste vérifie ses sources.|reporter||
photographe|nom|Métiers|Personne qui prend des photographies.|Le photographe capte la lumière du matin.|||
architecte|nom|Métiers|Personne qui conçoit les plans des bâtiments.|L'architecte dessine la future école.|||
ingénieur|nom masculin|Métiers|Personne qui conçoit des machines, des ponts ou des systèmes techniques.|L'ingénieur calcule la solidité du pont.|technicien||
informaticien|nom masculin|Métiers|Personne qui travaille sur les ordinateurs et les programmes.|L'informaticien corrige le programme.|développeur||
vendeur|nom masculin|Métiers|Personne qui vend des produits dans un magasin.|Le vendeur conseille les clients.|commerçant|client, acheteur
coiffeur|nom masculin|Métiers|Personne qui coupe et coiffe les cheveux.|Le coiffeur taille la barbe avec soin.|barbier||
pilote|nom|Métiers|Personne qui conduit un avion ou un véhicule de course.|Le pilote annonce l'atterrissage.|aviateur|passager
marin|nom masculin|Métiers|Personne qui navigue sur les mers, sur un bateau.|Le marin regarde l'horizon.|navigateur||
vétérinaire|nom|Métiers|Médecin des animaux.|Le vétérinaire soigne le chat blessé.|||
bibliothécaire|nom|Métiers|Personne qui s'occupe d'une bibliothèque et conseille les lecteurs.|La bibliothécaire recommande un roman.|||
traducteur|nom masculin|Métiers|Personne qui fait passer un texte d'une langue à une autre.|Le traducteur cherche le mot juste.|interprète||
""".trimIndent()

private val RAW4 = """
pain|nom masculin|Cuisine|Aliment de base fait de farine, d'eau et de levure, cuit au four.|Un pain croustillant encore chaud.|baguette, miche||
fromage|nom masculin|Cuisine|Aliment fait à partir du lait caillé, aux goûts très variés.|Un fromage affiné au goût fort.|||
soupe|nom féminin|Cuisine|Plat liquide chaud, souvent aux légumes, servi dans une assiette creuse.|Une soupe de légumes d'hiver.|potage, velouté||
salade|nom féminin|Cuisine|Plat de légumes crus assaisonnés, ou la laitue elle-même.|Une salade fraîche avec des tomates.|crudités||
pâtes|nom féminin pluriel|Cuisine|Aliment de semoule de blé, en formes variées, cuit à l'eau.|Des pâtes à la sauce tomate.|spaghettis, nouilles||
riz|nom masculin|Cuisine|Céréale aux petits grains blancs, base de nombreux plats.|Du riz parfumé en accompagnement.|||
gâteau|nom masculin|Cuisine|Pâtisserie sucrée, souvent pour les fêtes.|Un gâteau d'anniversaire au chocolat.|tarte, pâtisserie||
chocolat|nom masculin|Cuisine|Aliment sucré fait à partir du cacao.|Un carré de chocolat noir.|||
café|nom masculin|Cuisine|Boisson chaude et stimulante faite de grains torréfiés.|Un café serré le matin.|expresso||
thé|nom masculin|Cuisine|Boisson chaude faite en infusant des feuilles de thé.|Un thé vert à la menthe.|infusion, tisane||
miel|nom masculin|Cuisine|Substance sucrée produite par les abeilles.|Du miel sur une tartine.|nectar||
fruit|nom masculin|Cuisine|Partie comestible d'une plante, souvent sucrée, contenant les graines.|Un fruit bien mûr et juteux.|pomme, poire (exemples)|légume
légume|nom masculin|Cuisine|Plante ou partie de plante que l'on mange, souvent salée.|Des légumes du jardin.|légumes verts|fruit
pomme|nom féminin|Cuisine|Fruit rond du pommier, croquant et sucré.|Croquer une pomme rouge.|||
banane|nom féminin|Cuisine|Fruit jaune allongé, doux et nourrissant.|Une banane pour reprendre des forces.|||
citron|nom masculin|Cuisine|Fruit jaune au jus très acide.|Un filet de citron sur le poisson.|||
tomate|nom féminin|Cuisine|Fruit rouge que l'on mange comme un légume, en salade ou en sauce.|Une tomate bien rouge et parfumée.|||
carotte|nom féminin|Cuisine|Légume racine orange, croquant et légèrement sucré.|Des carottes râpées au citron.|||
oignon|nom masculin|Cuisine|Légume à bulbe qui parfume les plats et fait pleurer en le coupant.|Faire revenir l'oignon dans la poêle.|||
ail|nom masculin|Cuisine|Petit bulbe au goût fort qui relève les plats.|Une gousse d'ail dans la sauce.|||
sel|nom masculin|Cuisine|Substance blanche qui relève le goût des aliments.|Une pincée de sel suffit.|sodium|sucre
sucre|nom masculin|Cuisine|Substance douce qui rend les aliments et boissons sucrés.|Un peu de sucre dans le café.|sucre en poudre|sel
huile|nom féminin|Cuisine|Liquide gras tiré de plantes ou de fruits, pour cuisiner.|De l'huile d'olive sur la salade.|||
beurre|nom masculin|Cuisine|Matière grasse jaune obtenue à partir de la crème du lait.|Du beurre fondu sur les pâtes.|margarine||
farine|nom féminin|Cuisine|Poudre obtenue en broyant des céréales, base du pain et des gâteaux.|De la farine de blé tamisée.|||
œuf|nom masculin|Cuisine|Produit pondu par la poule, que l'on mange cuit de mille façons.|Un œuf à la coque le matin.|||
lait|nom masculin|Cuisine|Liquide blanc produit par les mammifères, boisson et ingrédient.|Un verre de lait frais.|||
recette|nom féminin|Cuisine|Liste d'ingrédients et d'étapes pour préparer un plat.|Suivre la recette pas à pas.|préparation||
four|nom masculin|Cuisine|Appareil fermé qui chauffe pour cuire les aliments.|Le gâteau cuit au four.|||
poêle|nom féminin|Cuisine|Ustensile plat à manche pour faire frire ou revenir les aliments.|Faire sauter les légumes à la poêle.|||
sport|nom masculin|Sport|Activité physique pratiquée pour le plaisir, la santé ou la compétition.|Le sport entretient le corps et l'esprit.|activité physique||
course|nom féminin|Sport|Action de courir, ou compétition de vitesse.|Une course de dix kilomètres.|sprint, marathon||
football|nom masculin|Sport|Sport d'équipe où l'on pousse un ballon au pied vers le but adverse.|Un match de football entre amis.|foot||
basket|nom masculin|Sport|Sport d'équipe où l'on lance un ballon dans un panier en hauteur.|Marquer un panier au basket.|basket-ball||
tennis|nom masculin|Sport|Sport de raquette où l'on renvoie une balle par-dessus un filet.|Un match de tennis en trois sets.|||
natation|nom féminin|Sport|Sport qui consiste à nager.|La natation muscle tout le corps.|nage||
cyclisme|nom masculin|Sport|Sport pratiqué à vélo, sur route ou sur piste.|Le cyclisme en montagne demande des jambes.|vélo||
boxe|nom féminin|Sport|Sport de combat où l'on frappe avec des gants, selon des règles strictes.|Un entraînement de boxe intense.|||
judo|nom masculin|Sport|Art martial japonais de projections et de prises au sol.|Le judo apprend le respect et l'équilibre.|||
escalade|nom féminin|Sport|Sport qui consiste à grimper des parois rocheuses ou des murs.|L'escalade demande force et concentration.|grimpe||
ski|nom masculin|Sport|Sport de glisse sur la neige, avec de longues planches aux pieds.|Faire du ski en poudreuse.|||
musculation|nom féminin|Sport|Entraînement avec des charges pour renforcer les muscles.|La musculation se fait avec régularité.|renforcement musculaire||
entraînement|nom masculin|Sport|Préparation régulière pour progresser dans un sport.|Un entraînement de deux heures.|préparation, séance|repos, compétition
champion|nom masculin|Sport|Vainqueur d'une compétition sportive.|Le champion lève le trophée.|vainqueur, lauréat|perdant
victoire|nom féminin|Sport|Succès remporté sur un adversaire.|Une victoire arrachée à la dernière minute.|triomphe, succès|défaite
défaite|nom féminin|Sport|Perte d'un match ou d'une compétition.|Une défaite qui apprend beaucoup.|échec, revers|victoire
équipe|nom féminin|Sport|Groupe de personnes qui jouent ou travaillent ensemble.|Une équipe soudée gagne ensemble.|groupe, collectif|adversaire
arbitre|nom|Sport|Personne qui fait respecter les règles pendant un match.|L'arbitre siffle la fin du match.|juge||
médaille|nom féminin|Sport|Disque de métal offert en récompense, souvent d'or, d'argent ou de bronze.|Une médaille d'or aux Jeux olympiques.|trophée, récompense||
record|nom masculin|Sport|Meilleure performance jamais réalisée dans une épreuve.|Battre le record du monde.|||
endurance|nom féminin|Sport|Capacité à tenir un effort longtemps.|L'endurance se construit semaine après semaine.|résistance, souffle||
souplesse|nom féminin|Sport|Capacité du corps à se plier et s'étirer facilement.|La souplesse s'entretient par les étirements.|élasticité|raideur
équilibre|nom masculin|Sport|Position stable du corps, ou juste mesure entre plusieurs choses.|Garder l'équilibre sur une poutre.|stabilité|déséquilibre
maison|nom féminin|Noms du quotidien|Bâtiment où l'on habite.|Une maison avec un jardin.|habitation, foyer||
appartement|nom masculin|Noms du quotidien|Logement dans un immeuble, composé de plusieurs pièces.|Un appartement lumineux au troisième étage.|logement||
chambre|nom féminin|Noms du quotidien|Pièce où l'on dort.|Une chambre calme donnant sur le jardin.|pièce à coucher||
cuisine|nom féminin|Noms du quotidien|Pièce où l'on prépare les repas ; aussi l'art de préparer les plats.|La cuisine sent bon le pain chaud.|||
jardin|nom masculin|Noms du quotidien|Terrain près d'une maison où l'on cultive fleurs et légumes.|Un jardin plein de roses.|potager, verger||
porte|nom féminin|Noms du quotidien|Panneau qui ferme ou ouvre l'entrée d'une pièce ou d'un bâtiment.|Fermer la porte doucement.|entrée, portail||
fenêtre|nom féminin|Noms du quotidien|Ouverture dans un mur, fermée par des vitres, qui laisse entrer lumière et air.|Ouvrir la fenêtre au matin.|vitre, baie||
table|nom féminin|Noms du quotidien|Meuble plat sur pieds, pour manger ou travailler.|Mettre la table pour six personnes.|bureau||
chaise|nom féminin|Noms du quotidien|Siège à dossier pour une personne.|Une chaise en bois près de la fenêtre.|siège, tabouret||
lit|nom masculin|Noms du quotidien|Meuble pour dormir.|Un lit douillet avec une couette chaude.|couche||
livre|nom masculin|Noms du quotidien|Ensemble de pages reliées contenant un texte.|Un livre qu'on ne peut pas lâcher.|ouvrage, roman||
cahier|nom masculin|Noms du quotidien|Ensemble de feuilles reliées pour écrire.|Un cahier de notes bien tenu.|carnet||
stylo|nom masculin|Noms du quotidien|Instrument pour écrire à l'encre.|Un stylo qui glisse bien sur le papier.|plume, crayon||
clé|nom féminin|Noms du quotidien|Petit objet métallique qui ouvre une serrure ; aussi ce qui permet de comprendre.|La clé de la réussite, c'est la régularité.|clef||
téléphone|nom masculin|Noms du quotidien|Appareil pour parler à distance et, aujourd'hui, faire bien plus.|Un téléphone qui tient toute la journée.|portable, mobile||
ordinateur|nom masculin|Noms du quotidien|Machine électronique qui traite l'information et les programmes.|Un ordinateur rapide pour travailler.|PC, machine||
voiture|nom féminin|Noms du quotidien|Véhicule à moteur pour transporter des personnes sur la route.|Une voiture électrique silencieuse.|auto, automobile||
vélo|nom masculin|Noms du quotidien|Véhicule à deux roues que l'on fait avancer en pédalant.|Aller au travail à vélo.|bicyclette, cycle||
train|nom masculin|Noms du quotidien|Ensemble de wagons qui roulent sur des rails.|Le train traverse la campagne.|TGV, métro (exemples)||
avion|nom masculin|Noms du quotidien|Appareil volant qui transporte des passagers dans le ciel.|L'avion décolle vers le sud.|||
bateau|nom masculin|Noms du quotidien|Embarcation qui flotte et navigue sur l'eau.|Un bateau de pêche rentre au port.|navire, voilier||
rue|nom féminin|Noms du quotidien|Voie bordée de maisons dans une ville ou un village.|Une rue piétonne pleine de cafés.|avenue, ruelle||
ville|nom féminin|Noms du quotidien|Grande agglomération où vivent beaucoup d'habitants.|Une ville animée jour et nuit.|cité, agglomération|village, campagne
village|nom masculin|Noms du quotidien|Petite agglomération à la campagne.|Un village de pierre au bord de la rivière.|bourg|ville
école|nom féminin|Noms du quotidien|Lieu où les enfants apprennent à lire, écrire et compter.|L'école du village rouvre en septembre.|établissement scolaire||
hôpital|nom masculin|Noms du quotidien|Établissement où l'on soigne les malades et les blessés.|L'hôpital accueille les urgences jour et nuit.|clinique||
magasin|nom masculin|Noms du quotidien|Lieu où l'on vend des produits.|Un magasin de fruits et légumes.|boutique, commerce||
marché|nom masculin|Noms du quotidien|Lieu, souvent en plein air, où des marchands vendent leurs produits.|Le marché du samedi matin.|foire, halles||
argent|nom masculin|Noms du quotidien|Monnaie et moyens de paiement ; aussi métal précieux gris.|Économiser un peu d'argent chaque mois.|monnaie, fonds||
temps|nom masculin|Noms du quotidien|Durée qui passe ; aussi l'état du ciel (beau ou mauvais temps).|Le temps passe vite quand on s'amuse.|durée, météo||
heure|nom féminin|Noms du quotidien|Unité de temps de soixante minutes ; moment précis de la journée.|Il est trois heures de l'après-midi.|moment||
jour|nom masculin|Noms du quotidien|Période de vingt-quatre heures, ou partie éclairée par le soleil.|Un jour de repos bien mérité.|journée|nuit
nuit|nom féminin|Noms du quotidien|Période sombre entre le coucher et le lever du soleil.|Une nuit étoilée et silencieuse.|obscurité|jour
matin|nom masculin|Noms du quotidien|Début de la journée, après le lever du soleil.|Un café au petit matin.|aube, matinée|soir
soir|nom masculin|Noms du quotidien|Fin de la journée, quand le soleil se couche.|Une promenade le soir après le repas.|crépuscule, soirée|matin
semaine|nom féminin|Noms du quotidien|Période de sept jours, du lundi au dimanche.|Une semaine bien remplie.|||
année|nom féminin|Noms du quotidien|Période de douze mois.|Une année de progrès et de rencontres.|an||
famille|nom féminin|Noms du quotidien|Ensemble des personnes liées par le sang ou le mariage, vivant souvent ensemble.|Une famille unie et joyeuse.|parents, proches||
ami|nom masculin|Noms du quotidien|Personne avec qui l'on a un lien d'affection et de confiance.|Un ami sur qui compter.|copain, proche|ennemi
enfant|nom|Noms du quotidien|Jeune être humain, ou fils et fille de quelqu'un.|Un enfant qui découvre le monde.|gamin, petit|adulte
""".trimIndent()

private val RAW5 = """
avoir le cœur sur la main|expression|Expressions|Être très généreux et prêt à aider.|Elle a le cœur sur la main, toujours là pour les autres.|être généreux||
mettre la main à la pâte|expression|Expressions|Participer activement à un travail collectif.|Tout le monde met la main à la pâte pour la fête.|aider, participer||
coûter les yeux de la tête|expression|Expressions|Coûter très cher.|Cette réparation coûte les yeux de la tête.|coûter une fortune||
avoir la tête dans les nuages|expression|Expressions|Être rêveur, distrait, loin de la réalité.|Il a la tête dans les nuages pendant le cours.|rêvasser|avoir les pieds sur terre
avoir les pieds sur terre|expression|Expressions|Être réaliste et concret.|Elle garde les pieds sur terre malgré le succès.|être réaliste|avoir la tête dans les nuages
tomber dans les pommes|expression|Expressions|S'évanouir.|Il est tombé dans les pommes sous la chaleur.|s'évanouir||
poser un lapin|expression|Expressions|Ne pas venir à un rendez-vous sans prévenir.|Il m'a posé un lapin hier soir.|faire faux bond||
raconter des salades|expression|Expressions|Raconter des histoires fausses ou exagérées.|Arrête de raconter des salades !|mentir, inventer||
être dans la lune|expression|Expressions|Être distrait, penser à autre chose.|Encore dans la lune pendant la réunion.|être distrait|être concentré
avoir un chat dans la gorge|expression|Expressions|Avoir la voix enrouée, du mal à parler.|J'ai un chat dans la gorge ce matin.|être enroué||
donner sa langue au chat|expression|Expressions|Renoncer à deviner une réponse.|Je donne ma langue au chat, dis-moi la réponse.|abandonner la devinette||
avoir le cafard|expression|Expressions|Être triste, déprimé, sans énergie.|Il a le cafard depuis quelques jours.|être déprimé|avoir la pêche
avoir la pêche|expression|Expressions|Être en pleine forme, plein d'énergie.|Ce matin, j'ai la pêche !|être en forme|avoir le cafard
casser les pieds|expression|Expressions|Énerver, agacer quelqu'un.|Ce bruit me casse les pieds.|agacer, énerver||
tourner autour du pot|expression|Expressions|Ne pas dire directement ce qu'on pense.|Arrête de tourner autour du pot et dis-le.|hésiter à dire|aller droit au but
aller droit au but|expression|Expressions|Dire ou faire les choses directement, sans détour.|Allons droit au but : voici le problème.|être direct|tourner autour du pot
prendre son temps|expression|Expressions|Faire les choses calmement, sans se presser.|Prends ton temps, rien ne presse.|ne pas se presser|se dépêcher
perdre son temps|expression|Expressions|Passer du temps sans rien faire d'utile.|On perd son temps à attendre.|gaspiller son temps|gagner du temps
gagner du temps|expression|Expressions|Faire en sorte d'avoir plus de temps disponible.|Ce raccourci nous fait gagner du temps.|économiser du temps|perdre son temps
briser la glace|expression|Expressions|Faire disparaître la gêne au début d'une rencontre.|Une blague a brisé la glace.|détendre l'atmosphère||
mettre de l'eau dans son vin|expression|Expressions|Devenir moins exigeant, accepter un compromis.|Il a mis de l'eau dans son vin pour s'entendre.|faire des concessions|camper sur ses positions
avoir le bras long|expression|Expressions|Avoir beaucoup d'influence et de relations utiles.|Il a le bras long dans cette ville.|être influent||
être sur la même longueur d'onde|expression|Expressions|Se comprendre parfaitement, penser de la même façon.|Nous sommes sur la même longueur d'onde.|se comprendre||
voir la vie en rose|expression|Expressions|Être optimiste, voir le bon côté des choses.|Elle voit toujours la vie en rose.|être optimiste|broyer du noir
broyer du noir|expression|Expressions|Avoir des idées sombres, être déprimé.|Il broie du noir depuis la défaite.|être déprimé|voir la vie en rose
faire d'une pierre deux coups|expression|Expressions|Obtenir deux résultats avec une seule action.|En venant ici, je fais d'une pierre deux coups.|doubler l'efficacité||
jeter l'éponge|expression|Expressions|Abandonner, renoncer à continuer.|Après des mois d'efforts, il jette l'éponge.|abandonner|persévérer, tenir bon
tenir bon|expression|Expressions|Résister, ne pas abandonner malgré les difficultés.|Tiens bon, la fin approche.|résister, persévérer|jeter l'éponge
mettre les bouchées doubles|expression|Expressions|Travailler deux fois plus vite pour rattraper un retard.|Il faut mettre les bouchées doubles avant vendredi.|accélérer||
avoir du pain sur la planche|expression|Expressions|Avoir beaucoup de travail à faire.|Nous avons du pain sur la planche cette semaine.|avoir beaucoup à faire||
rouler sur l'or|expression|Expressions|Être très riche.|Il ne roule pas sur l'or, mais il s'en sort.|être riche|tirer le diable par la queue
tirer le diable par la queue|expression|Expressions|Avoir du mal à joindre les deux bouts, manquer d'argent.|En fin de mois, il tire le diable par la queue.|être fauché|rouler sur l'or
se lever du pied gauche|expression|Expressions|Être de mauvaise humeur dès le matin.|Il s'est levé du pied gauche aujourd'hui.|être grognon||
avoir la main verte|expression|Expressions|Savoir bien faire pousser les plantes.|Elle a la main verte, tout pousse chez elle.|être bon jardinier||
dormir comme un loir|expression|Expressions|Dormir profondément et longtemps.|Après la marche, il dort comme un loir.|dormir profondément||
manger comme un oiseau|expression|Expressions|Manger très peu.|Elle mange comme un oiseau.|manger peu|manger comme quatre
courir comme un dératé|expression|Expressions|Courir très vite.|Il court comme un dératé pour attraper le bus.|courir vite||
être fier comme un paon|expression|Expressions|Être très fier, parfois un peu vaniteux.|Fier comme un paon de sa réussite.|être très fier||
doux comme un agneau|expression|Expressions|Très doux et gentil, sans agressivité.|Ce chien est doux comme un agneau.|très gentil||
verre / vert / vers|homophones|Homophones|Verre : récipient pour boire. Vert : couleur de l'herbe. Vers : direction, ou ligne de poésie.|Un verre d'eau, un champ vert, marcher vers la mer.|||
mer / mère / maire|homophones|Homophones|Mer : grande étendue d'eau salée. Mère : maman. Maire : personne qui dirige une commune.|La mer est calme, ma mère sourit, le maire inaugure la place.|||
père / paire / perd|homophones|Homophones|Père : papa. Paire : ensemble de deux choses. Perd : il perd, du verbe perdre.|Mon père a une paire de gants, il ne les perd jamais.|||
sang / sans / cent|homophones|Homophones|Sang : liquide rouge du corps. Sans : privé de. Cent : nombre 100.|Sans peur, il a couru cent mètres, le sang battait fort.|||
temps / tant|homophones|Homophones|Temps : durée ou météo. Tant : tellement, en si grande quantité.|Il a tant travaillé qu'il n'a plus de temps.|||
cours / court / cour|homophones|Homophones|Cours : leçon, ou je cours. Court : bref, ou il court. Cour : espace extérieur d'un bâtiment.|Le cours est court, on joue dans la cour.|||
foi / foie / fois|homophones|Homophones|Foi : croyance profonde. Foie : organe du corps. Fois : occasion, répétition.|Une fois par an, il vérifie son foie, avec foi.|||
poids / pois / poix|homophones|Homophones|Poids : masse d'un objet. Pois : petit légume vert rond. Poix : matière collante des pins.|Le poids des pois dans le panier.|||
sein / saint / sain|homophones|Homophones|Sein : poitrine. Saint : personne très vertueuse reconnue par l'Église. Sain : en bonne santé.|Un repas sain, un saint homme.|||
conte / compte / comte|homophones|Homophones|Conte : histoire imaginaire. Compte : calcul ou compte en banque. Comte : titre de noblesse.|Le conte du comte qui ne savait pas compter son compte.|||
mur / mûr|homophones|Homophones|Mur : paroi d'un bâtiment. Mûr : fruit prêt à être mangé.|Un fruit mûr tombe près du mur.|||
sur / sûr|homophones|Homophones|Sur : dessus, ou à propos de. Sûr : certain, sans danger.|Je suis sûr que le livre est sur la table.|||
a / à|homophones|Homophones|A : il a, du verbe avoir. À : préposition de lieu ou de but.|Il a rendez-vous à midi à la gare.|||
et / est|homophones|Homophones|Et : relie deux éléments. Est : il est, du verbe être.|Il est content et fier.|||
son / sont|homophones|Homophones|Son : le sien, ou bruit. Sont : ils sont, du verbe être.|Ils sont là, son sac est prêt.|||
on / ont|homophones|Homophones|On : pronom indéfini (les gens, nous). Ont : ils ont, du verbe avoir.|On dit qu'ils ont raison.|||
ou / où|homophones|Homophones|Ou : choix entre deux possibilités. Où : lieu.|Tu viens ou tu restes ? Où vas-tu ?|||
la / là|homophones|Homophones|La : article féminin. Là : à cet endroit.|La clé est là, sur la table.|||
peu / peut|homophones|Homophones|Peu : petite quantité. Peut : il peut, du verbe pouvoir.|Il peut faire beaucoup avec peu.|||
plus tôt / plutôt|homophones|Homophones|Plus tôt : avant, de bonne heure. Plutôt : de préférence.|Viens plus tôt, plutôt le matin.|||
côté / coter|homophones|Homophones|Côté : bord, face d'une chose. Coter : donner une note ou un prix.|De ce côté de la rue, les maisons sont bien cotées.|||
tache / tâche|homophones|Homophones|Tache : marque sale. Tâche : travail à faire.|Une tache sur la chemise, une tâche à finir.|||
jeune / jeûne|homophones|Homophones|Jeune : qui n'est pas vieux. Jeûne : période sans manger.|Un jeune homme en période de jeûne.|||
côte / cote|homophones|Homophones|Côte : bord de mer, ou os de la poitrine. Cote : valeur, note, popularité.|La côte bretonne a une cote de popularité élevée.|||
hôte / ôte|homophones|Homophones|Hôte : personne qui reçoit ou qui est reçue. Ôte : il ôte, du verbe ôter (enlever).|L'hôte ôte son manteau en entrant.|||
saut / sot / seau|homophones|Homophones|Saut : bond. Sot : bête, sans intelligence. Seau : récipient pour l'eau.|Un sot fait un saut et renverse le seau.|||
chaîne / chêne|homophones|Homophones|Chaîne : suite d'anneaux, ou chaîne de télévision. Chêne : grand arbre aux glands.|Un chêne centenaire, une chaîne en or.|||
dès / des|homophones|Homophones|Dès : à partir de. Des : article pluriel.|Dès le matin, des oiseaux chantent.|||
près / prêt|homophones|Homophones|Près : à côté, pas loin. Prêt : préparé, disposé.|Je suis prêt, je reste près de toi.|||
""".trimIndent()

private val RAW6 = """
abécédaire|nom masculin|Mots rares|Livre ou liste présentant les lettres d'un alphabet, souvent pour les enfants.|Un abécédaire illustré pour apprendre à lire.|alphabet illustré||
concision|nom féminin|Mots rares|Qualité d'un propos exprimé en peu de mots, sans perdre l'essentiel.|La concision rend le message plus fort.|brièveté, sobriété|longueur, verbiage
éphémère|adjectif|Mots rares|Qui ne dure qu'un temps très court.|Une beauté éphémère comme la rosée du matin.|fugace, passager|durable, éternel
équivoque|adjectif|Mots rares|Qui peut être compris de plusieurs façons.|Une réponse équivoque qui ne dit ni oui ni non.|ambigu, double|clair, net
nuance|nom féminin|Mots rares|Différence légère qui précise le sens ou la valeur d'une chose.|Une nuance de bleu entre ciel et mer.|subtilité, teinte||
sérendipité|nom féminin|Mots rares|Fait de découvrir quelque chose d'heureux par hasard, en cherchant autre chose.|Par sérendipité, il a trouvé son métier en voyageant.|hasard heureux||
pétrichor|nom masculin|Mots rares|Odeur de la terre après la pluie.|Le pétrichor monte du jardin après l'averse.|odeur de pluie||
apricité|nom féminin|Mots rares|Chaleur du soleil en hiver, douceur de ses rayons quand il fait froid.|Profiter de l'apricité sur un banc en janvier.|||
psithurisme|nom masculin|Mots rares|Murmure du vent dans les feuilles des arbres.|Le psithurisme berce la sieste sous les pins.|||
limerence|nom féminin|Mots rares|État d'obsession amoureuse, où l'on pense sans cesse à quelqu'un.|La limerence des premiers mois d'amour.|||
vellichor|nom masculin|Mots rares|Étrange tristesse devant les vieux livres qu'on n'aura jamais le temps de lire.|Le vellichor des grandes bibliothèques.|||
sonder|verbe|Mots rares|Chercher à connaître ce qui est caché, ou réaliser que chaque passant a une vie aussi riche que la sienne.|Sonder les intentions de quelqu'un.|explorer, interroger||
ineffable|adjectif|Mots rares|Qu'on ne peut pas exprimer avec des mots.|Une joie ineffable devant le nouveau-né.|indicible, indescriptible|banal, ordinaire
indicible|adjectif|Mots rares|Qu'on ne peut pas dire, trop fort pour les mots.|Un bonheur indicible.|ineffable, indescriptible||
fugace|adjectif|Mots rares|Qui disparaît vite, qui ne dure pas.|Un sourire fugace sur son visage.|éphémère, passager|durable
éternel|adjectif|Mots rares|Qui n'a ni commencement ni fin, qui dure toujours.|Un amour éternel, dit le poème.|immortel, perpétuel|éphémère, passager
lumière|nom féminin|Mots rares|Ce qui éclaire et rend les choses visibles ; aussi clarté de l'esprit.|La lumière du matin entre par la fenêtre.|clarté, éclat|obscurité, ténèbres
crépuscule|nom masculin|Mots rares|Moment où le soleil se couche et où la lumière diminue.|Le crépuscule teinte le ciel d'orange.|tombée du jour, soir|aube, aurore
aurore|nom féminin|Mots rares|Première lumière du jour, avant le lever du soleil.|L'aurore rosit les sommets.|aube, point du jour|crépuscule
aube|nom féminin|Mots rares|Moment où le jour commence à paraître.|Se lever à l'aube pour marcher.|aurore, petit matin|nuit, crépuscule
silence|nom masculin|Mots rares|Absence de bruit ou de parole.|Le silence de la forêt enneigée.|calme, mutisme|bruit, vacarme
vacarme|nom masculin|Mots rares|Grand bruit désagréable et confus.|Le vacarme des travaux dès sept heures.|tumulte, tapage|silence, calme
murmure|nom masculin|Mots rares|Bruit léger et continu, ou parole à voix très basse.|Le murmure du ruisseau.|chuchotement, bruissement|cri, vacarme
écho|nom masculin|Mots rares|Répétition d'un son renvoyé par un obstacle.|L'écho répond dans la vallée.|résonance||
horizon|nom masculin|Mots rares|Ligne lointaine où le ciel semble toucher la terre ou la mer.|Le soleil disparaît à l'horizon.|lointain||
infini|nom masculin|Mots rares|Ce qui n'a pas de limite, immense sans fin.|L'infini des étoiles donne le vertige.|immensité|limite, fini
vertige|nom masculin|Mots rares|Sensation de tournis et de peur devant le vide ou la hauteur.|Le vertige au bord de la falaise.|étourdissement||
abîme|nom masculin|Mots rares|Gouffre très profond, au propre comme au figuré.|Un abîme de tristesse dans ses yeux.|gouffre, précipice|sommet
sommet|nom masculin|Mots rares|Point le plus haut d'une montagne ou d'une réussite.|Atteindre le sommet avant midi.|cime, pic|base, fond
cime|nom féminin|Mots rares|Partie la plus haute d'un arbre ou d'une montagne.|La cime des pins touche le ciel.|sommet, faîte|racine, pied
flâner|verbe|Mots rares|Se promener sans but précis, en prenant son temps.|Flâner dans les rues le dimanche.|se balader, musarder|se presser
musarder|verbe|Mots rares|Perdre son temps agréablement, flâner sans se presser.|Musarder le long de la rivière.|flâner, traîner||
dépaysement|nom masculin|Mots rares|Sentiment d'être dans un lieu très différent de ses habitudes.|Le dépaysement total des pays lointains.|exotisme||
nostalgie douce|expression|Mots rares|Regret tendre d'un passé heureux, sans amertume.|Une nostalgie douce en revoyant les photos.|||
éblouissement|nom masculin|Mots rares|Aveuglement passager par une lumière trop forte, ou admiration intense.|L'éblouissement du soleil sur la neige.|aveuglement, émerveillement||
frisson|nom masculin|Mots rares|Tremblement léger du corps, de froid ou d'émotion.|Un frisson de joie en entendant la nouvelle.|tremblement, chair de poule||
soupir|nom masculin|Mots rares|Expiration longue et audible, de soulagement ou de tristesse.|Un soupir de soulagement après l'effort.|||
rêverie|nom féminin|Mots rares|État de l'esprit qui laisse vagabonder les pensées.|Perdu dans sa rêverie devant la fenêtre.|songerie, méditation||
méditation|nom féminin|Mots rares|Réflexion profonde et calme, ou pratique pour apaiser l'esprit.|La méditation du matin avant le travail.|contemplation, recueillement|agitation
contemplation|nom féminin|Mots rares|Regard long et admiratif porté sur quelque chose de beau.|La contemplation du ciel étoilé.|admiration, méditation||
hardiesse|nom féminin|Mots rares|Courage audacieux, qui ose sans peur.|La hardiesse de tenter l'impossible.|audace, bravoure|timidité, prudence
vaillance|nom féminin|Mots rares|Courage et valeur au combat ou dans l'épreuve.|La vaillance des secouristes.|bravoure, courage|lâcheté
splendeur|nom féminin|Mots rares|Beauté éclatante et majestueuse.|La splendeur des palais anciens.|magnificence, éclat|misère, laideur
majesté|nom féminin|Mots rares|Grandeur noble et imposante qui inspire le respect.|La majesté des grandes montagnes.|grandeur, noblesse||
harmonie|nom féminin|Mots rares|Accord agréable entre plusieurs éléments, sons ou couleurs.|L'harmonie des couleurs du tableau.|équilibre, accord|désordre, dissonance
dissonance|nom féminin|Mots rares|Manque d'accord entre des sons ou des idées, qui choque l'oreille ou l'esprit.|Une dissonance dans la mélodie.|désaccord|harmonie, consonance
mélodie|nom féminin|Mots rares|Suite de sons musicaux agréables à entendre.|Une mélodie qui reste dans la tête.|air, chant||
rythme|nom masculin|Mots rares|Retour régulier de temps forts et faibles, en musique ou dans la vie.|Le rythme des saisons.|cadence, tempo||
poésie|nom féminin|Mots rares|Art d'écrire en vers ou en images qui touchent l'âme.|La poésie dit l'essentiel en peu de mots.|vers, lyrisme|prose ordinaire
prose|nom féminin|Mots rares|Écriture ordinaire, sans vers ni rimes.|Un roman écrit en prose claire.|texte ordinaire|poésie, vers
""".trimIndent()

private val RAW7 = """
musique|nom féminin|Arts et culture|Art de combiner les sons de façon agréable et expressive.|La musique adoucit les journées difficiles.|mélodie, harmonie|bruit
peinture|nom féminin|Arts et culture|Art de représenter avec des couleurs, ou tableau ainsi créé.|Une peinture aux couleurs éclatantes.|toile, tableau||
dessin|nom masculin|Arts et culture|Représentation par des traits, au crayon ou à l'encre.|Un dessin d'enfant plein de vie.|croquis, esquisse||
sculpture|nom féminin|Arts et culture|Art de tailler ou modeler une matière pour créer des formes.|Une sculpture de marbre blanc.|statue||
théâtre|nom masculin|Arts et culture|Art de jouer des histoires sur scène devant un public.|Une pièce de théâtre drôle et touchante.|scène, spectacle||
cinéma|nom masculin|Arts et culture|Art et industrie du film, projeté sur grand écran.|Aller au cinéma le vendredi soir.|film, septième art||
roman|nom masculin|Arts et culture|Long récit imaginaire en prose, avec des personnages.|Un roman qu'on lit d'une traite.|récit, fiction|nouvelle (plus court)
nouvelle|nom féminin|Arts et culture|Récit imaginaire court ; aussi information récente.|Une nouvelle de dix pages, dense et belle.|récit court|roman
conte|nom masculin|Arts et culture|Récit merveilleux ou imaginaire, souvent pour les enfants.|Un conte de fées avant de dormir.|histoire, fable||
fable|nom féminin|Arts et culture|Petit récit, souvent avec des animaux, qui donne une leçon de vie.|La fable du lièvre et de la tortue.|conte moral||
poème|nom masculin|Arts et culture|Texte en vers ou en prose rythmée, qui exprime des émotions.|Un poème sur la mer et le vent.|vers, poésie||
chanson|nom féminin|Arts et culture|Texte chanté sur une mélodie.|Une chanson qui traverse les générations.|air, refrain||
danse|nom féminin|Arts et culture|Art de bouger le corps en rythme, souvent sur de la musique.|La danse classique demande des années de travail.|||
photographie|nom féminin|Arts et culture|Image obtenue par un appareil qui capte la lumière.|Une photographie de famille jaunie par le temps.|photo, cliché||
musée|nom masculin|Arts et culture|Lieu où l'on conserve et expose des œuvres et des objets précieux.|Visiter un musée le dimanche.|galerie, exposition||
bibliothèque|nom féminin|Arts et culture|Lieu où l'on conserve et emprunte des livres.|La bibliothèque du quartier est un trésor.|médiathèque||
culture|nom féminin|Arts et culture|Ensemble des connaissances, des arts et des traditions d'un peuple.|La culture se partage et grandit.|savoir, civilisation|ignorance
tradition|nom féminin|Arts et culture|Habitude transmise de génération en génération.|La tradition du repas du dimanche.|coutume, usage|nouveauté
coutume|nom féminin|Arts et culture|Habitude partagée par un groupe ou un pays.|Une coutume locale pleine de charme.|tradition, usage||
fête|nom féminin|Arts et culture|Jour de célébration et de réjouissance.|Une fête de village avec musique et danse.|célébration, festival|deuil
festival|nom masculin|Arts et culture|Grande fête consacrée à un art, musique, cinéma ou théâtre.|Un festival de jazz en plein air.|fête, manifestation||
artiste|nom|Arts et culture|Personne qui crée des œuvres d'art.|Un artiste sensible aux couleurs.|créateur||
œuvre|nom féminin|Arts et culture|Création d'un artiste ou résultat d'un long travail.|Une œuvre qui traverse les siècles.|création, chef-d'œuvre||
chef-d'œuvre|nom masculin|Arts et culture|Œuvre d'une qualité exceptionnelle, la meilleure d'un artiste.|Ce tableau est un chef-d'œuvre.|merveille||
inspiration|nom féminin|Arts et culture|Élan créateur qui donne des idées à l'artiste.|L'inspiration vient en marchant.|souffle créateur|panne d'idées
créativité|nom féminin|Arts et culture|Capacité à inventer des idées et des formes nouvelles.|La créativité des enfants est sans limite.|imagination, inventivité|routine
imagination|nom féminin|Arts et culture|Faculté d'inventer des images et des histoires dans son esprit.|Une imagination débordante.|fantaisie, inventivité|réalité brute
talent|nom masculin|Arts et culture|Aptitude remarquable dans un domaine.|Un talent naturel pour le dessin.|don, aptitude||
public|nom masculin|Arts et culture|Ensemble des spectateurs ou des lecteurs d'une œuvre.|Le public applaudit à tout rompre.|spectateurs, audience|artiste (en face)
applaudissement|nom masculin|Arts et culture|Bruit des mains qui se frappent pour montrer son admiration.|Des applaudissements nourris à la fin.|ovation, bravos|huées, sifflets
société|nom féminin|Société|Ensemble des personnes qui vivent ensemble sous des règles communes.|Une société qui protège les plus faibles.|collectivité, communauté|individu seul
citoyen|nom masculin|Société|Personne qui appartient à un pays et y a des droits et des devoirs.|Un citoyen qui vote et s'informe.|habitant||
liberté|nom féminin|Société|Pouvoir d'agir et de penser sans contrainte injuste.|La liberté de dire ce qu'on pense.|indépendance, autonomie|esclavage, oppression
égalité|nom féminin|Société|Principe selon lequel tous ont les mêmes droits.|L'égalité des chances pour tous les enfants.|équité|inégalité, injustice
justice|nom féminin|Société|Principe de donner à chacun ce qui lui revient ; aussi institution qui juge.|La justice doit être la même pour tous.|équité, droit|injustice
injustice|nom féminin|Société|Acte ou situation contraire à la justice.|Réparer une injustice ancienne.|iniquité|justice, équité
droit|nom masculin|Société|Ensemble des règles qui organisent la vie en société ; aussi ce qui est permis.|Le droit de s'exprimer librement.|loi, règle|devoir (en face)
loi|nom féminin|Société|Règle votée qui s'impose à tous dans un pays.|Respecter la loi protège tout le monde.|règle, code||
devoir|nom masculin|Société|Ce qu'on est obligé de faire moralement ou légalement.|Le devoir de protéger les enfants.|obligation|droit (en face)
respect|nom masculin|Société|Considération et égard envers quelqu'un ou quelque chose.|Le respect des aînés et des différences.|égard, considération|mépris, irrespect
tolérance|nom féminin|Société|Acceptation des idées et des modes de vie différents des siens.|La tolérance fait vivre ensemble.|ouverture, acceptation|intolérance
solidarité|nom féminin|Société|Entraide entre les membres d'un groupe face aux difficultés.|La solidarité des voisins après l'inondation.|entraide, soutien|égoïsme, indifférence
entraide|nom féminin|Société|Aide mutuelle entre personnes.|L'entraide entre générations.|solidarité, soutien||
paix|nom féminin|Société|Absence de guerre et de conflit, état de tranquillité.|Vivre en paix avec ses voisins.|harmonie, calme|guerre, conflit
guerre|nom féminin|Société|Conflit armé entre pays ou groupes.|La guerre détruit des vies entières.|conflit, combat|paix
élection|nom féminin|Société|Choix par le vote des personnes qui vont gouverner ou représenter.|Une élection très serrée.|vote, scrutin||
vote|nom masculin|Société|Acte de choisir par un bulletin ou à main levée.|Chaque vote compte.|scrutin, suffrage||
gouvernement|nom masculin|Société|Ensemble des personnes qui dirigent un pays.|Le gouvernement annonce une nouvelle loi.|pouvoir, État||
mairie|nom féminin|Société|Bâtiment et administration d'une commune, dirigés par le maire.|Aller à la mairie pour un papier officiel.|hôtel de ville||
commune|nom féminin|Société|Plus petite division administrative, ville ou village avec son maire.|Une commune de deux mille habitants.|municipalité||
école publique|nom féminin|Société|École gratuite ouverte à tous les enfants, financée par l'État.|L'école publique du quartier.|||
travail|nom masculin|Société|Activité professionnelle ou effort pour produire quelque chose.|Un travail qui a du sens.|emploi, métier|repos, chômage
chômage|nom masculin|Société|Situation d'une personne sans emploi qui en cherche un.|Le chômage touche beaucoup de jeunes.|sans-emploi|emploi, travail
retraite|nom féminin|Société|Période de la vie après la fin du travail professionnel.|Une retraite active et voyageuse.|pension||
richesse|nom féminin|Société|Abondance de biens et d'argent, ou grande valeur.|La richesse d'une culture.|fortune, abondance|pauvreté, misère
pauvreté|nom féminin|Société|Manque de ressources pour vivre dignement.|Lutter contre la pauvreté des enfants.|misère, dénuement|richesse, aisance
avenir|nom masculin|Société|Temps qui vient après le présent, ce qui va arriver.|Préparer l'avenir des enfants.|futur, demain|passé
passé|nom masculin|Société|Temps écoulé, ce qui a déjà eu lieu.|Apprendre des erreurs du passé.|autrefois, histoire|avenir, futur
voyage|nom masculin|Voyage et lieux|Déplacement loin de chez soi, pour découvrir ou se reposer.|Un voyage en train à travers l'Europe.|périple, escapade|retour, sédentarité
aventure|nom féminin|Voyage et lieux|Événement imprévu et excitant, voyage plein de surprises.|Partir à l'aventure sac au dos.|expédition, péripétie|routine
carte|nom féminin|Voyage et lieux|Dessin qui représente un lieu vu du ciel, pour se repérer.|Lire une carte avant de partir.|plan, atlas||
boussole|nom féminin|Voyage et lieux|Instrument dont l'aiguille indique toujours le nord.|La boussole évite de se perdre en forêt.|||
nord|nom masculin|Voyage et lieux|Direction vers le pôle Nord, opposée au sud.|Le vent du nord est froid.|septentrion|sud
sud|nom masculin|Voyage et lieux|Direction opposée au nord, vers le soleil à midi dans notre hémisphère.|Partir vers le sud et la chaleur.|midi|nord
est|nom masculin|Voyage et lieux|Direction où le soleil se lève.|Le soleil se lève à l'est.|levant, orient|ouest
ouest|nom masculin|Voyage et lieux|Direction où le soleil se couche.|Le vent d'ouest apporte la pluie.|couchant, occident|est
frontière|nom féminin|Voyage et lieux|Limite entre deux pays ou deux régions.|Passer la frontière en train.|limite, confins||
pays|nom masculin|Voyage et lieux|Territoire d'une nation, avec ses habitants et son gouvernement.|Un pays de montagnes et de lacs.|nation, État||
capitale|nom féminin|Voyage et lieux|Ville principale d'un pays, siège du gouvernement.|Paris est la capitale de la France.|métropole||
port|nom masculin|Voyage et lieux|Lieu au bord de la mer ou d'un fleuve où les bateaux accostent.|Les bateaux de pêche rentrent au port.|havre, rade||
gare|nom féminin|Voyage et lieux|Bâtiment où les trains s'arrêtent pour les voyageurs.|La gare grouille de voyageurs.|station||
aéroport|nom masculin|Voyage et lieux|Lieu où les avions décollent et atterrissent.|L'aéroport est loin du centre-ville.|aérodrome||
hôtel|nom masculin|Voyage et lieux|Établissement où les voyageurs louent une chambre pour la nuit.|Un petit hôtel familial près de la plage.|auberge, hébergement||
camping|nom masculin|Voyage et lieux|Lieu aménagé pour dormir sous la tente ou en caravane.|Un camping sous les pins, près de la rivière.|||
tente|nom féminin|Voyage et lieux|Abri en toile que l'on monte pour dormir dehors.|Monter la tente avant la nuit.|campement||
sac à dos|nom masculin|Voyage et lieux|Sac porté sur le dos pour transporter ses affaires en voyage ou en randonnée.|Un sac à dos bien équilibré.|sac de randonnée||
randonnée|nom féminin|Voyage et lieux|Longue marche en pleine nature, pour le plaisir.|Une randonnée jusqu'au lac de montagne.|marche, trek||
sentier|nom masculin|Voyage et lieux|Chemin étroit en pleine nature.|Un sentier forestier bien balisé.|chemin, piste|route, autoroute
route|nom féminin|Voyage et lieux|Voie aménagée pour les véhicules entre les lieux.|La route serpente entre les collines.|chaussée, voie|sentier
pont|nom masculin|Voyage et lieux|Construction qui permet de franchir une rivière ou un vide.|Un vieux pont de pierre sur la rivière.|viaduc, passerelle||
château|nom masculin|Voyage et lieux|Grande demeure fortifiée ou luxueuse, souvent ancienne.|Un château qui domine la vallée.|forteresse, palais||
église|nom féminin|Voyage et lieux|Bâtiment de culte chrétien, avec souvent un clocher.|L'église du village sonne midi.|cathédrale, chapelle||
place|nom féminin|Voyage et lieux|Espace public ouvert au milieu d'une ville ou d'un village.|La place du marché le samedi.|esplanade, parvis||
quartier|nom masculin|Voyage et lieux|Partie d'une ville avec son caractère propre.|Un quartier vivant plein de cafés.|secteur, arrondissement||
banlieue|nom féminin|Voyage et lieux|Ensemble des communes autour d'une grande ville.|La banlieue s'étend loin autour de la capitale.|périphérie|centre-ville
campagne|nom féminin|Voyage et lieux|Espace rural de champs, de fermes et de villages.|La campagne au printemps sent bon.|ruralité|ville
ferme|nom féminin|Voyage et lieux|Exploitation agricole avec bâtiments, champs et animaux.|Une ferme où l'on élève des vaches.|exploitation agricole||
phare|nom masculin|Voyage et lieux|Tour lumineuse au bord de la mer qui guide les bateaux.|Le phare clignote dans la nuit.|balise||
""".trimIndent()

/** Tous les mots du dictionnaire intégré, prêts à afficher. */
val BUILTIN_WORDS: List<WordEntry> by lazy {
    val parts = listOf(RAW, RAW2, RAW3, RAW4, RAW5, RAW6, RAW7, RAW_EXTRA_030)
    val result = mutableListOf<WordEntry>()
    var index = 0
    for (part in parts) {
        for (line in part.lines()) {
            val clean = line.trim()
            if (clean.isEmpty()) continue
            val f = clean.split("|")
            if (f.size < 4) continue
            index++
            result.add(WordEntry(
                id = "builtin-$index",
                word = f[0].trim(), nature = f[1].trim(), category = f[2].trim(),
                definition = f[3].trim(),
                example = f.getOrNull(4)?.trim().orEmpty(),
                synonyms = f.getOrNull(5)?.trim().orEmpty(),
                antonyms = f.getOrNull(6)?.trim().orEmpty()
            ))
        }
    }
    result
}
