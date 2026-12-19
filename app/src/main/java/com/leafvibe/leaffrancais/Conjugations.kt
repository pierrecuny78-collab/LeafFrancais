package com.leafvibe.leaffrancais

/**
 * Conjugaisons de base des verbes les plus fréquents, rédigées pour l'application.
 * Format : présent | passé composé | imparfait | futur, formes je / tu / il / nous / vous / ils
 * séparées par des virgules quand elles diffèrent.
 */
data class Conjugation(val present: String, val passeCompose: String, val imparfait: String, val futur: String,
    val conditionnel: String = "", val imperatif: String = "")

private val CONJUGATIONS: Map<String, Conjugation> = mapOf(
    "etre" to Conjugation("je suis, tu es, il est, nous sommes, vous êtes, ils sont",
        "j'ai été, tu as été, il a été, nous avons été, vous avez été, ils ont été",
        "j'étais, tu étais, il était, nous étions, vous étiez, ils étaient",
        "je serai, tu seras, il sera, nous serons, vous serez, ils seront"),
    "avoir" to Conjugation("j'ai, tu as, il a, nous avons, vous avez, ils ont",
        "j'ai eu, tu as eu, il a eu, nous avons eu, vous avez eu, ils ont eu",
        "j'avais, tu avais, il avait, nous avions, vous aviez, ils avaient",
        "j'aurai, tu auras, il aura, nous aurons, vous aurez, ils auront"),
    "aller" to Conjugation("je vais, tu vas, il va, nous allons, vous allez, ils vont",
        "je suis allé, tu es allé, il est allé, nous sommes allés, vous êtes allés, ils sont allés",
        "j'allais, tu allais, il allait, nous allions, vous alliez, ils allaient",
        "j'irai, tu iras, il ira, nous irons, vous irez, ils iront"),
    "faire" to Conjugation("je fais, tu fais, il fait, nous faisons, vous faites, ils font",
        "j'ai fait, tu as fait, il a fait, nous avons fait, vous avez fait, ils ont fait",
        "je faisais, tu faisais, il faisait, nous faisions, vous faisiez, ils faisaient",
        "je ferai, tu feras, il fera, nous ferons, vous ferez, ils feront"),
    "dire" to Conjugation("je dis, tu dis, il dit, nous disons, vous dites, ils disent",
        "j'ai dit, tu as dit, il a dit, nous avons dit, vous avez dit, ils ont dit",
        "je disais, tu disais, il disait, nous disions, vous disiez, ils disaient",
        "je dirai, tu diras, il dira, nous dirons, vous direz, ils diront"),
    "pouvoir" to Conjugation("je peux, tu peux, il peut, nous pouvons, vous pouvez, ils peuvent",
        "j'ai pu, tu as pu, il a pu, nous avons pu, vous avez pu, ils ont pu",
        "je pouvais, tu pouvais, il pouvait, nous pouvions, vous pouviez, ils pouvaient",
        "je pourrai, tu pourras, il pourra, nous pourrons, vous pourrez, ils pourront"),
    "vouloir" to Conjugation("je veux, tu veux, il veut, nous voulons, vous voulez, ils veulent",
        "j'ai voulu, tu as voulu, il a voulu, nous avons voulu, vous avez voulu, ils ont voulu",
        "je voulais, tu voulais, il voulait, nous voulions, vous vouliez, ils voulaient",
        "je voudrai, tu voudras, il voudra, nous voudrons, vous voudrez, ils voudront"),
    "savoir" to Conjugation("je sais, tu sais, il sait, nous savons, vous savez, ils savent",
        "j'ai su, tu as su, il a su, nous avons su, vous avez su, ils ont su",
        "je savais, tu savais, il savait, nous savions, vous saviez, ils savaient",
        "je saurai, tu sauras, il saura, nous saurons, vous saurez, ils sauront"),
    "venir" to Conjugation("je viens, tu viens, il vient, nous venons, vous venez, ils viennent",
        "je suis venu, tu es venu, il est venu, nous sommes venus, vous êtes venus, ils sont venus",
        "je venais, tu venais, il venait, nous venions, vous veniez, ils venaient",
        "je viendrai, tu viendras, il viendra, nous viendrons, vous viendrez, ils viendront"),
    "voir" to Conjugation("je vois, tu vois, il voit, nous voyons, vous voyez, ils voient",
        "j'ai vu, tu as vu, il a vu, nous avons vu, vous avez vu, ils ont vu",
        "je voyais, tu voyais, il voyait, nous voyions, vous voyiez, ils voyaient",
        "je verrai, tu verras, il verra, nous verrons, vous verrez, ils verront"),
    "aimer" to Conjugation("j'aime, tu aimes, il aime, nous aimons, vous aimez, ils aiment",
        "j'ai aimé, tu as aimé, il a aimé, nous avons aimé, vous avez aimé, ils ont aimé",
        "j'aimais, tu aimais, il aimait, nous aimions, vous aimiez, ils aimaient",
        "j'aimerai, tu aimeras, il aimera, nous aimerons, vous aimerez, ils aimeront"),
    "parler" to Conjugation("je parle, tu parles, il parle, nous parlons, vous parlez, ils parlent",
        "j'ai parlé, tu as parlé, il a parlé, nous avons parlé, vous avez parlé, ils ont parlé",
        "je parlais, tu parlais, il parlait, nous parlions, vous parliez, ils parlaient",
        "je parlerai, tu parleras, il parlera, nous parlerons, vous parlerez, ils parleront"),
    "manger" to Conjugation("je mange, tu manges, il mange, nous mangeons, vous mangez, ils mangent",
        "j'ai mangé, tu as mangé, il a mangé, nous avons mangé, vous avez mangé, ils ont mangé",
        "je mangeais, tu mangeais, il mangeait, nous mangions, vous mangiez, ils mangeaient",
        "je mangerai, tu mangeras, il mangera, nous mangerons, vous mangerez, ils mangeront"),
    "apprendre" to Conjugation("j'apprends, tu apprends, il apprend, nous apprenons, vous apprenez, ils apprennent",
        "j'ai appris, tu as appris, il a appris, nous avons appris, vous avez appris, ils ont appris",
        "j'apprenais, tu apprenais, il apprenait, nous apprenions, vous appreniez, ils apprenaient",
        "j'apprendrai, tu apprendras, il apprendra, nous apprendrons, vous apprendrez, ils apprendront"),
    "comprendre" to Conjugation("je comprends, tu comprends, il comprend, nous comprenons, vous comprenez, ils comprennent",
        "j'ai compris, tu as compris, il a compris, nous avons compris, vous avez compris, ils ont compris",
        "je comprenais, tu comprenais, il comprenait, nous comprenions, vous compreniez, ils comprenaient",
        "je comprendrai, tu comprendras, il comprendra, nous comprendrons, vous comprendrez, ils comprendront"),
    "ecrire" to Conjugation("j'écris, tu écris, il écrit, nous écrivons, vous écrivez, ils écrivent",
        "j'ai écrit, tu as écrit, il a écrit, nous avons écrit, vous avez écrit, ils ont écrit",
        "j'écrivais, tu écrivais, il écrivait, nous écrivions, vous écriviez, ils écrivaient",
        "j'écrirai, tu écriras, il écrira, nous écrirons, vous écrirez, ils écriront"),
    "lire" to Conjugation("je lis, tu lis, il lit, nous lisons, vous lisez, ils lisent",
        "j'ai lu, tu as lu, il a lu, nous avons lu, vous avez lu, ils ont lu",
        "je lisais, tu lisais, il lisait, nous lisions, vous lisiez, ils lisaient",
        "je lirai, tu liras, il lira, nous lirons, vous lirez, ils liront"),
    "dormir" to Conjugation("je dors, tu dors, il dort, nous dormons, vous dormez, ils dorment",
        "j'ai dormi, tu as dormi, il a dormi, nous avons dormi, vous avez dormi, ils ont dormi",
        "je dormais, tu dormais, il dormait, nous dormions, vous dormiez, ils dormaient",
        "je dormirai, tu dormiras, il dormira, nous dormirons, vous dormirez, ils dormiront"),
    "courir" to Conjugation("je cours, tu cours, il court, nous courons, vous courez, ils courent",
        "j'ai couru, tu as couru, il a couru, nous avons couru, vous avez couru, ils ont couru",
        "je courais, tu courais, il courait, nous courions, vous couriez, ils couraient",
        "je courrai, tu courras, il courra, nous courrons, vous courrez, ils courront"),
    "devoir" to Conjugation("je dois, tu dois, il doit, nous devons, vous devez, ils doivent",
        "j'ai dû, tu as dû, il a dû, nous avons dû, vous avez dû, ils ont dû",
        "je devais, tu devais, il devait, nous devions, vous deviez, ils devaient",
        "je devrai, tu devras, il devra, nous devrons, vous devrez, ils devront"),
    "mettre" to Conjugation("je mets, tu mets, il met, nous mettons, vous mettez, ils mettent",
        "j'ai mis, tu as mis, il a mis, nous avons mis, vous avez mis, ils ont mis",
        "je mettais, tu mettais, il mettait, nous mettions, vous mettiez, ils mettaient",
        "je mettrai, tu mettras, il mettra, nous mettrons, vous mettrez, ils mettront"),
    "prendre" to Conjugation("je prends, tu prends, il prend, nous prenons, vous prenez, ils prennent",
        "j'ai pris, tu as pris, il a pris, nous avons pris, vous avez pris, ils ont pris",
        "je prenais, tu prenais, il prenait, nous prenions, vous preniez, ils prenaient",
        "je prendrai, tu prendras, il prendra, nous prendrons, vous prendrez, ils prendront"),
    "donner" to Conjugation("je donne, tu donnes, il donne, nous donnons, vous donnez, ils donnent",
        "j'ai donné, tu as donné, il a donné, nous avons donné, vous avez donné, ils ont donné",
        "je donnais, tu donnais, il donnait, nous donnions, vous donniez, ils donnaient",
        "je donnerai, tu donneras, il donnera, nous donnerons, vous donnerez, ils donneront"),
    "trouver" to Conjugation("je trouve, tu trouves, il trouve, nous trouvons, vous trouvez, ils trouvent",
        "j'ai trouvé, tu as trouvé, il a trouvé, nous avons trouvé, vous avez trouvé, ils ont trouvé",
        "je trouvais, tu trouvais, il trouvait, nous trouvions, vous trouviez, ils trouvaient",
        "je trouverai, tu trouveras, il trouvera, nous trouverons, vous trouverez, ils trouveront"),
    "penser" to Conjugation("je pense, tu penses, il pense, nous pensons, vous pensez, ils pensent",
        "j'ai pensé, tu as pensé, il a pensé, nous avons pensé, vous avez pensé, ils ont pensé",
        "je pensais, tu pensais, il pensait, nous pensions, vous pensiez, ils pensaient",
        "je penserai, tu penseras, il pensera, nous penserons, vous penserez, ils penseront")
)

fun conjugationFor(word: WordEntry): Conjugation? = ALL_CONJUGATIONS[word.key]
fun conjugationCount(): Int = ALL_CONJUGATIONS.size

/**
 * Extension 0.3.0 : conjugaisons générées proprement pour les verbes réguliers
 * en -er, -ir (type finir) et -re (type attendre), plus les irréguliers fréquents
 * écrits explicitement. Présent, passé composé, imparfait, futur, conditionnel, impératif.
 */
private fun pronounJe(form: String): String =
    if (form.firstOrNull()?.lowercaseChar() in listOf('a', 'e', 'i', 'o', 'u', 'y', 'à', 'é', 'è', 'ê', 'h')) "j'$form" else "je $form"

private fun sixForms(forms: List<String>): String {
    require(forms.size == 6)
    return listOf(pronounJe(forms[0]), "tu ${forms[1]}", "il ${forms[2]}",
        "nous ${forms[3]}", "vous ${forms[4]}", "ils ${forms[5]}").joinToString(", ")
}

private fun auxForms(aux: String, participle: String): String {
    val auxPresent = if (aux == "être") listOf("suis", "es", "est", "sommes", "êtes", "sont")
        else listOf("ai", "as", "a", "avons", "avez", "ont")
    val parts = if (aux == "être") listOf(participle, participle, participle,
        participle + "s", participle + "s", participle + "s") else List(6) { participle }
    return sixForms(auxPresent.zip(parts) { a, p -> "$a $p" })
}

/** Verbe régulier en -er (avec ajustements -ger / -cer pour nous et l'imparfait). */
private fun regularEr(infinitive: String, aux: String = "avoir"): Conjugation {
    val stem = infinitive.dropLast(2)
    val nousStem = when {
        infinitive.endsWith("ger") -> stem + "e"
        infinitive.endsWith("cer") -> stem.dropLast(1) + "ç"
        else -> stem
    }
    val present = sixForms(listOf(stem + "e", stem + "es", stem + "e",
        nousStem + "ons", stem + "ez", stem + "ent"))
    val imparfait = sixForms(listOf(nousStem + "ais", nousStem + "ais", nousStem + "ait",
        stem + "ions", stem + "iez", nousStem + "aient"))
    val futurStem = infinitive
    val futur = sixForms(listOf(futurStem + "ai", futurStem + "as", futurStem + "a",
        futurStem + "ons", futurStem + "ez", futurStem + "ont"))
    val conditionnel = sixForms(listOf(futurStem + "ais", futurStem + "ais", futurStem + "ait",
        futurStem + "ions", futurStem + "iez", futurStem + "aient"))
    return Conjugation(present, auxForms(aux, stem + "é"), imparfait, futur, conditionnel,
        "${stem}e, ${nousStem}ons, ${stem}ez")
}

/** Verbe régulier en -ir type finir (je finis, nous finissons). */
private fun regularIr(infinitive: String, aux: String = "avoir"): Conjugation {
    val stem = infinitive.dropLast(2)
    val present = sixForms(listOf(stem + "is", stem + "is", stem + "it",
        stem + "issons", stem + "issez", stem + "issent"))
    val imparfait = sixForms(listOf(stem + "issais", stem + "issais", stem + "issait",
        stem + "issions", stem + "issiez", stem + "issaient"))
    val futur = sixForms(listOf(infinitive + "ai", infinitive + "as", infinitive + "a",
        infinitive + "ons", infinitive + "ez", infinitive + "ont"))
    val conditionnel = sixForms(listOf(infinitive + "ais", infinitive + "ais", infinitive + "ait",
        infinitive + "ions", infinitive + "iez", infinitive + "aient"))
    return Conjugation(present, auxForms(aux, stem + "i"), imparfait, futur, conditionnel,
        "${stem}is, ${stem}issons, ${stem}issez")
}

/** Verbe régulier en -re type attendre (j'attends, nous attendons). */
private fun regularRe(infinitive: String, aux: String = "avoir"): Conjugation {
    val stem = infinitive.dropLast(2)
    val present = sixForms(listOf(stem + "s", stem + "s", stem,
        stem + "ons", stem + "ez", stem + "ent"))
    val imparfait = sixForms(listOf(stem + "ais", stem + "ais", stem + "ait",
        stem + "ions", stem + "iez", stem + "aient"))
    val futurStem = infinitive.dropLast(1)
    val futur = sixForms(listOf(futurStem + "ai", futurStem + "as", futurStem + "a",
        futurStem + "ons", futurStem + "ez", futurStem + "ont"))
    val conditionnel = sixForms(listOf(futurStem + "ais", futurStem + "ais", futurStem + "ait",
        futurStem + "ions", futurStem + "iez", futurStem + "aient"))
    return Conjugation(present, auxForms(aux, stem + "u"), imparfait, futur, conditionnel,
        "${stem}s, ${stem}ons, ${stem}ez")
}

private val GENERATED_CONJUGATIONS: Map<String, Conjugation> = buildMap {
    // Réguliers en -er présents dans le dictionnaire (auxiliaire être signalé).
    listOf("adorer", "enseigner", "expliquer", "écouter", "regarder", "observer", "créer",
        "inventer", "partager", "aider", "protéger", "voyager", "explorer", "rêver", "imaginer", "décider", "commencer", "terminer", "continuer", "arrêter", "échouer",
        "essayer", "oser", "souhaiter", "travailler", "marcher", "danser", "chanter", "pleurer",
        "compter", "mesurer", "peser", "jouer", "habiter", "porter", "montrer", "demander",
        "changer", "nager").forEach { put(normalize(it), regularEr(it)) }
    listOf("arriver", "rester", "tomber", "monter", "descendre", "entrer", "rentrer", "retourner")
        .forEach { put(normalize(it), regularEr(it, aux = "être")) }
    // Réguliers en -ir / -re.
    listOf("finir", "réfléchir", "grandir", "remplir", "applaudir", "obéir", "choisir", "réussir")
        .forEach { put(normalize(it), regularIr(it)) }
    listOf("attendre", "entendre", "perdre", "vendre", "répondre", "défendre")
        .forEach { put(normalize(it), regularRe(it)) }
    // Irréguliers fréquents, formes écrites explicitement.
    put("ouvrir", Conjugation(
        "j'ouvre, tu ouvres, il ouvre, nous ouvrons, vous ouvrez, ils ouvrent",
        "j'ai ouvert, tu as ouvert, il a ouvert, nous avons ouvert, vous avez ouvert, ils ont ouvert",
        "j'ouvrais, tu ouvrais, il ouvrait, nous ouvrions, vous ouvriez, ils ouvraient",
        "j'ouvrirai, tu ouvriras, il ouvrira, nous ouvrirons, vous ouvrirez, ils ouvriront",
        "j'ouvrirais, tu ouvrirais, il ouvrirait, nous ouvririons, vous ouvririez, ils ouvriraient",
        "ouvre, ouvrons, ouvrez"))
    put("partir", Conjugation(
        "je pars, tu pars, il part, nous partons, vous partez, ils partent",
        "je suis parti, tu es parti, il est parti, nous sommes partis, vous êtes partis, ils sont partis",
        "je partais, tu partais, il partait, nous partions, vous partiez, ils partaient",
        "je partirai, tu partiras, il partira, nous partirons, vous partirez, ils partiront",
        "je partirais, tu partirais, il partirait, nous partirions, vous partiriez, ils partiraient",
        "pars, partons, partez"))
    put("sortir", Conjugation(
        "je sors, tu sors, il sort, nous sortons, vous sortez, ils sortent",
        "je suis sorti, tu es sorti, il est sorti, nous sommes sortis, vous êtes sortis, ils sont sortis",
        "je sortais, tu sortais, il sortait, nous sortions, vous sortiez, ils sortaient",
        "je sortirai, tu sortiras, il sortira, nous sortirons, vous sortirez, ils sortiront",
        "je sortirais, tu sortirais, il sortirait, nous sortirions, vous sortiriez, ils sortiraient",
        "sors, sortons, sortez"))
    put("suivre", Conjugation(
        "je suis, tu suis, il suit, nous suivons, vous suivez, ils suivent",
        "j'ai suivi, tu as suivi, il a suivi, nous avons suivi, vous avez suivi, ils ont suivi",
        "je suivais, tu suivais, il suivait, nous suivions, vous suiviez, ils suivaient",
        "je suivrai, tu suivras, il suivra, nous suivrons, vous suivrez, ils suivront",
        "je suivrais, tu suivrais, il suivrait, nous suivrions, vous suivriez, ils suivraient",
        "suis, suivons, suivez"))
    put("vivre", Conjugation(
        "je vis, tu vis, il vit, nous vivons, vous vivez, ils vivent",
        "j'ai vécu, tu as vécu, il a vécu, nous avons vécu, vous avez vécu, ils ont vécu",
        "je vivais, tu vivais, il vivait, nous vivions, vous viviez, ils vivaient",
        "je vivrai, tu vivras, il vivra, nous vivrons, vous vivrez, ils vivront",
        "je vivrais, tu vivrais, il vivrait, nous vivrions, vous vivriez, ils vivraient",
        "vis, vivons, vivez"))
    put("connaitre", Conjugation(
        "je connais, tu connais, il connaît, nous connaissons, vous connaissez, ils connaissent",
        "j'ai connu, tu as connu, il a connu, nous avons connu, vous avez connu, ils ont connu",
        "je connaissais, tu connaissais, il connaissait, nous connaissions, vous connaissiez, ils connaissaient",
        "je connaîtrai, tu connaîtras, il connaîtra, nous connaîtrons, vous connaîtrez, ils connaîtront",
        "je connaîtrais, tu connaîtrais, il connaîtrait, nous connaîtrions, vous connaîtriez, ils connaîtraient",
        "connais, connaissons, connaissez"))
    put("recevoir", Conjugation(
        "je reçois, tu reçois, il reçoit, nous recevons, vous recevez, ils reçoivent",
        "j'ai reçu, tu as reçu, il a reçu, nous avons reçu, vous avez reçu, ils ont reçu",
        "je recevais, tu recevais, il recevait, nous recevions, vous receviez, ils recevaient",
        "je recevrai, tu recevras, il recevra, nous recevrons, vous recevrez, ils recevront",
        "je recevrais, tu recevrais, il recevrait, nous recevrions, vous recevriez, ils recevraient",
        "reçois, recevons, recevez"))
    put("croire", Conjugation(
        "je crois, tu crois, il croit, nous croyons, vous croyez, ils croient",
        "j'ai cru, tu as cru, il a cru, nous avons cru, vous avez cru, ils ont cru",
        "je croyais, tu croyais, il croyait, nous croyions, vous croyiez, ils croyaient",
        "je croirai, tu croiras, il croira, nous croirons, vous croirez, ils croiront",
        "je croirais, tu croirais, il croirait, nous croirions, vous croiriez, ils croiraient",
        "crois, croyons, croyez"))
    put("conduire", Conjugation(
        "je conduis, tu conduis, il conduit, nous conduisons, vous conduisez, ils conduisent",
        "j'ai conduit, tu as conduit, il a conduit, nous avons conduit, vous avez conduit, ils ont conduit",
        "je conduisais, tu conduisais, il conduisait, nous conduisions, vous conduisiez, ils conduisaient",
        "je conduirai, tu conduiras, il conduira, nous conduirons, vous conduirez, ils conduiront",
        "je conduirais, tu conduirais, il conduirait, nous conduirions, vous conduiriez, ils conduiraient",
        "conduis, conduisons, conduisez"))
    put("tenir", Conjugation(
        "je tiens, tu tiens, il tient, nous tenons, vous tenez, ils tiennent",
        "j'ai tenu, tu as tenu, il a tenu, nous avons tenu, vous avez tenu, ils ont tenu",
        "je tenais, tu tenais, il tenait, nous tenions, vous teniez, ils tenaient",
        "je tiendrai, tu tiendras, il tiendra, nous tiendrons, vous tiendrez, ils tiendront",
        "je tiendrais, tu tiendrais, il tiendrait, nous tiendrions, vous tiendriez, ils tiendraient",
        "tiens, tenons, tenez"))
    put("devenir", Conjugation(
        "je deviens, tu deviens, il devient, nous devenons, vous devenez, ils deviennent",
        "je suis devenu, tu es devenu, il est devenu, nous sommes devenus, vous êtes devenus, ils sont devenus",
        "je devenais, tu devenais, il devenait, nous devenions, vous deveniez, ils devenaient",
        "je deviendrai, tu deviendras, il deviendra, nous deviendrons, vous deviendrez, ils deviendront",
        "je deviendrais, tu deviendrais, il deviendrait, nous deviendrions, vous deviendriez, ils deviendraient",
        "deviens, devenons, devenez"))
    put("envoyer", Conjugation(
        "j'envoie, tu envoies, il envoie, nous envoyons, vous envoyez, ils envoient",
        "j'ai envoyé, tu as envoyé, il a envoyé, nous avons envoyé, vous avez envoyé, ils ont envoyé",
        "j'envoyais, tu envoyais, il envoyait, nous envoyions, vous envoyiez, ils envoyaient",
        "j'enverrai, tu enverras, il enverra, nous enverrons, vous enverrez, ils enverront",
        "j'enverrais, tu enverrais, il enverrait, nous enverrions, vous enverriez, ils enverraient",
        "envoie, envoyons, envoyez"))
    put("appeler", Conjugation(
        "j'appelle, tu appelles, il appelle, nous appelons, vous appelez, ils appellent",
        "j'ai appelé, tu as appelé, il a appelé, nous avons appelé, vous avez appelé, ils ont appelé",
        "j'appelais, tu appelais, il appelait, nous appelions, vous appeliez, ils appelaient",
        "j'appellerai, tu appelleras, il appellera, nous appellerons, vous appellerez, ils appelleront",
        "j'appellerais, tu appellerais, il appellerait, nous appellerions, vous appelleriez, ils appelleraient",
        "appelle, appelons, appelez"))
    put("acheter", Conjugation(
        "j'achète, tu achètes, il achète, nous achetons, vous achetez, ils achètent",
        "j'ai acheté, tu as acheté, il a acheté, nous avons acheté, vous avez acheté, ils ont acheté",
        "j'achetais, tu achetais, il achetait, nous achetions, vous achetiez, ils achetaient",
        "j'achèterai, tu achèteras, il achètera, nous achèterons, vous achèterez, ils achèteront",
        "j'achèterais, tu achèterais, il achèterait, nous achèterions, vous achèteriez, ils achèteraient",
        "achète, achetons, achetez"))
    put("lever", Conjugation(
        "je lève, tu lèves, il lève, nous levons, vous levez, ils lèvent",
        "j'ai levé, tu as levé, il a levé, nous avons levé, vous avez levé, ils ont levé",
        "je levais, tu levais, il levait, nous levions, vous leviez, ils levaient",
        "je lèverai, tu lèveras, il lèvera, nous lèverons, vous lèverez, ils lèveront",
        "je lèverais, tu lèverais, il lèverait, nous lèverions, vous lèveriez, ils lèveraient",
        "lève, levons, levez"))
    put("preferer", Conjugation(
        "je préfère, tu préfères, il préfère, nous préférons, vous préférez, ils préfèrent",
        "j'ai préféré, tu as préféré, il a préféré, nous avons préféré, vous avez préféré, ils ont préféré",
        "je préférais, tu préférais, il préférait, nous préférions, vous préfériez, ils préféraient",
        "je préférerai, tu préféreras, il préférera, nous préférerons, vous préférerez, ils préféreront",
        "je préférerais, tu préférerais, il préférerait, nous préférerions, vous préféreriez, ils préféreraient",
        "préfère, préférons, préférez"))
    put("repeter", Conjugation(
        "je répète, tu répètes, il répète, nous répétons, vous répétez, ils répètent",
        "j'ai répété, tu as répété, il a répété, nous avons répété, vous avez répété, ils ont répété",
        "je répétais, tu répétais, il répétait, nous répétions, vous répétiez, ils répétaient",
        "je répéterai, tu répéteras, il répétera, nous répéterons, vous répéterez, ils répéteront",
        "je répéterais, tu répéterais, il répéterait, nous répéterions, vous répéteriez, ils répéteraient",
        "répète, répétons, répétez"))
    put("boire", Conjugation(
        "je bois, tu bois, il boit, nous buvons, vous buvez, ils boivent",
        "j'ai bu, tu as bu, il a bu, nous avons bu, vous avez bu, ils ont bu",
        "je buvais, tu buvais, il buvait, nous buvions, vous buviez, ils buvaient",
        "je boirai, tu boiras, il boira, nous boirons, vous boirez, ils boiront",
        "je boirais, tu boirais, il boirait, nous boirions, vous boiriez, ils boiraient",
        "bois, buvons, buvez"))
    put("rire", Conjugation(
        "je ris, tu ris, il rit, nous rions, vous riez, ils rient",
        "j'ai ri, tu as ri, il a ri, nous avons ri, vous avez ri, ils ont ri",
        "je riais, tu riais, il riait, nous riions, vous riiez, ils riaient",
        "je rirai, tu riras, il rira, nous rirons, vous rirez, ils riront",
        "je rirais, tu rirais, il rirait, nous ririons, vous ririez, ils riraient",
        "ris, rions, riez"))
    put("sourire", Conjugation(
        "je souris, tu souris, il sourit, nous sourions, vous souriez, ils sourient",
        "j'ai souri, tu as souri, il a souri, nous avons souri, vous avez souri, ils ont souri",
        "je souriais, tu souriais, il souriait, nous souriions, vous souriiez, ils souriaient",
        "je sourirai, tu souriras, il sourira, nous sourirons, vous sourirez, ils souriront",
        "je sourirais, tu sourirais, il sourirait, nous souririons, vous souririez, ils souriraient",
        "souris, sourions, souriez"))
    put("decouvrir", Conjugation(
        "je découvre, tu découvres, il découvre, nous découvrons, vous découvrez, ils découvrent",
        "j'ai découvert, tu as découvert, il a découvert, nous avons découvert, vous avez découvert, ils ont découvert",
        "je découvrais, tu découvrais, il découvrait, nous découvrions, vous découvriez, ils découvraient",
        "je découvrirai, tu découvriras, il découvrira, nous découvrirons, vous découvrirez, ils découvriront",
        "je découvrirais, tu découvrirais, il découvrirait, nous découvririons, vous découvririez, ils découvriraient",
        "découvre, découvrons, découvrez"))
    put("detruire", Conjugation(
        "je détruis, tu détruis, il détruit, nous détruisons, vous détruisez, ils détruisent",
        "j'ai détruit, tu as détruit, il a détruit, nous avons détruit, vous avez détruit, ils ont détruit",
        "je détruisais, tu détruisais, il détruisait, nous détruisions, vous détruisiez, ils détruisaient",
        "je détruirai, tu détruiras, il détruira, nous détruirons, vous détruirez, ils détruiront",
        "je détruirais, tu détruirais, il détruirait, nous détruirions, vous détruiriez, ils détruiraient",
        "détruis, détruisons, détruisez"))
    put("construire", Conjugation(
        "je construis, tu construis, il construit, nous construisons, vous construisez, ils construisent",
        "j'ai construit, tu as construit, il a construit, nous avons construit, vous avez construit, ils ont construit",
        "je construisais, tu construisais, il construisait, nous construisions, vous construisiez, ils construisaient",
        "je construirai, tu construiras, il construira, nous construirons, vous construirez, ils construiront",
        "je construirais, tu construirais, il construirait, nous construirions, vous construiriez, ils construiraient",
        "construis, construisons, construisez"))
    put("esperer", Conjugation(
        "j'espère, tu espères, il espère, nous espérons, vous espérez, ils espèrent",
        "j'ai espéré, tu as espéré, il a espéré, nous avons espéré, vous avez espéré, ils ont espéré",
        "j'espérais, tu espérais, il espérait, nous espérions, vous espériez, ils espéraient",
        "j'espérerai, tu espéreras, il espérera, nous espérerons, vous espérerez, ils espéreront",
        "j'espérerais, tu espérerais, il espérerait, nous espérerions, vous espéreriez, ils espéreraient",
        "espère, espérons, espérez"))
}

/** Toutes les conjugaisons : les 25 d'origine priment, l'extension complète. */
private val ALL_CONJUGATIONS: Map<String, Conjugation> = GENERATED_CONJUGATIONS + CONJUGATIONS
