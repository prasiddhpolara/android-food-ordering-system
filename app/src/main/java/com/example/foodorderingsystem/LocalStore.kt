package com.example.foodorderingsystem
import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
object LocalStore {
 private const val PREF="foodie_local_features"; private lateinit var app:Context
 fun init(c:Context){app=c.applicationContext}; private fun p()=app.getSharedPreferences(PREF,Context.MODE_PRIVATE)
 fun get(k:String,d:String="")=p().getString(k,d)?:d
 fun put(k:String,v:String){p().edit().putString(k,v).apply()}
 fun set(k:String)=p().getStringSet(k,emptySet())?.toMutableSet()?:mutableSetOf()
 fun saveSet(k:String,s:Set<String>){p().edit().putStringSet(k,s.toSet()).apply()}
 fun array(k:String)=try{JSONArray(get(k,"[]"))}catch(_:Exception){JSONArray()}
 fun append(k:String,o:JSONObject){val a=array(k);a.put(o);put(k,a.toString())}
 fun userName()=get("user_name"); fun loggedIn()=userName().isNotBlank()
 fun logout(){put("user_name","");put("user_email","")}
}
