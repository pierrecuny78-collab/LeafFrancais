package com.leafvibe.leaffrancais
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64

private val accent=Color(0xFFF97316)
private const val alias="leaffrancais_aes"
data class DictionaryEntry(val id:Long,val name:String,val definition:String,val category:String="Vocabulaire",val collection:String="Mes mots")
class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  val prefs=getSharedPreferences("leaffrancais",MODE_PRIVATE)
  fun key():SecretKey {
   val ks=java.security.KeyStore.getInstance("AndroidKeyStore").apply{load(null)}
   (ks.getKey(alias,null) as? SecretKey)?.let{return it}
   val gen=KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES,"AndroidKeyStore")
   gen.init(KeyGenParameterSpec.Builder(alias,KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).setRandomizedEncryptionRequired(true).build())
   return gen.generateKey()
  }
  fun encrypt(s:String):String {val c=Cipher.getInstance("AES/GCM/NoPadding");c.init(Cipher.ENCRYPT_MODE,key());val iv=c.iv;val data=c.doFinal(s.toByteArray(Charsets.UTF_8));return Base64.encodeToString(iv+data,Base64.NO_WRAP)}
  fun decrypt(s:String):String {val all=Base64.decode(s,Base64.NO_WRAP);val iv=all.copyOfRange(0,12);val data=all.copyOfRange(12,all.size);val c=Cipher.getInstance("AES/GCM/NoPadding");c.init(Cipher.DECRYPT_MODE,key(),GCMParameterSpec(128,iv));return String(c.doFinal(data),Charsets.UTF_8)}
  val raw=runCatching{JSONArray(prefs.getString("records","[]"))}.getOrElse{JSONArray()}
  val initial=(0 until raw.length()).mapNotNull{i->raw.optJSONObject(i)?.let{o->runCatching{DictionaryEntry(o.getLong("id"),o.getString("name"),decrypt(o.getString("secret")),o.optString("category","Vocabulaire"),o.optString("collection","Mes mots"))}.getOrNull()}}.ifEmpty{listOf(
   DictionaryEntry(1L,"abécédaire","Livre ou liste présentant les lettres d'un alphabet."),
   DictionaryEntry(2L,"bienveillance","Disposition à vouloir le bien d'autrui et à agir avec attention."),
   DictionaryEntry(3L,"concision","Qualité d'un propos exprimé en peu de mots, sans perdre l'essentiel."),
   DictionaryEntry(4L,"éphémère","Qui ne dure qu'un temps très court."),
   DictionaryEntry(5L,"équivoque","Qui peut être compris de plusieurs façons."),
   DictionaryEntry(6L,"persévérance","Volonté de poursuivre un effort malgré les difficultés."),
   DictionaryEntry(7L,"nuance","Différence légère qui précise le sens ou la valeur d'une chose."),
   DictionaryEntry(8L,"résilience","Capacité à se reconstruire après une difficulté."),
   DictionaryEntry(9L,"serein","Calme, paisible, sans agitation."),
   DictionaryEntry(10L,"ténacité","Fermeté à poursuivre un objectif malgré les obstacles.")
  )}
  setContent{
   var query by remember{mutableStateOf("")};var name by remember{mutableStateOf("")};var secret by remember{mutableStateOf("")};var category by remember{mutableStateOf("Personnel")};var collection by remember{mutableStateOf("Mes éléments")}
   val records= remember{mutableStateListOf<DictionaryEntry>().apply{addAll(initial)}}
   fun save(){val a=JSONArray();records.forEach{a.put(JSONObject().put("id",it.id).put("name",it.name).put("secret",encrypt(it.definition)).put("category",it.category).put("collection",it.collection))};prefs.edit().putString("records",a.toString()).apply()}
   MaterialTheme(colorScheme=darkColorScheme(primary=accent,background=Color(0xFF0F1B2B),surface=Color(0xFF192A3D))){
    Scaffold(containerColor=Color(0xFF0F1B2B)){pad->LazyColumn(Modifier.fillMaxSize().padding(pad).padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
     item{Text("LeafFrançais",style=MaterialTheme.typography.headlineMedium,color=Color.White);Text("Dictionnaire français · stockage local",color=accent)}
     item{OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher")},singleLine=true)}
     item{OutlinedTextField(name,{name=it},Modifier.fillMaxWidth(),label={Text(if("LeafFrancais"=="LeafLock")"Nom du compte / élément" else "Mot ou expression")})}
     item{OutlinedTextField(secret,{secret=it},Modifier.fillMaxWidth(),label={Text(if("LeafFrancais"=="LeafLock")"Mot de passe / note secrète" else "Définition / explication")})}
     item{OutlinedTextField(category,{category=it},Modifier.fillMaxWidth(),label={Text("Catégorie")},singleLine=true)}
     item{OutlinedTextField(collection,{collection=it},Modifier.fillMaxWidth(),label={Text("Collection")},singleLine=true)}
     item{Button(onClick={if(name.isNotBlank()&&secret.isNotBlank()){records.add(0,DictionaryEntry(System.currentTimeMillis(),name.trim(),secret,category.trim(),collection.trim()));save();name="";secret=""}},modifier=Modifier.fillMaxWidth()){Text("Enregistrer")}}
     item{Text(if("LeafFrancais"=="LeafLock")"Éléments protégés" else "Mon dictionnaire",color=accent,style=MaterialTheme.typography.titleLarge)}
     items(records.filter{it.name.contains(query,true)||it.definition.contains(query,true)||it.category.contains(query,true)||it.collection.contains(query,true)}){r->Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF192A3D))){Column(Modifier.padding(14.dp)){Text(r.name,color=Color.White,style=MaterialTheme.typography.titleMedium);Text(r.definition,color=Color.LightGray);Text("${r.category} · ${r.collection}",color=accent,style=MaterialTheme.typography.labelSmall);TextButton(onClick={records.remove(r);save()}){Text("Supprimer",color=accent)}}}}
     item{Text(if("LeafFrancais"=="LeafLock")"Les données sont chiffrées avec AES-GCM et une clé Android Keystore propre à l'appareil. Sauvegarde/export chiffré à ajouter avant tout changement d'appareil." else "Ajoute tes définitions, expressions, exemples et classe-les. Le contenu est conservé sur cet appareil.",color=Color.LightGray,style=MaterialTheme.typography.bodySmall)}
    }}
   }
  }
 }
}