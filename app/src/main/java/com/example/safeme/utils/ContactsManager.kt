package com.example.safeme.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.safeme.models.Contact
import org.json.JSONArray
import org.json.JSONObject

object ContactsManager {
    private const val PREF_NAME = "safeme_emergency_contacts"
    private const val KEY_CONTACTS = "contacts_list_json"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun getContacts(context: Context): MutableList<Contact> {
        val jsonString = getPrefs(context).getString(KEY_CONTACTS, null)
            ?: return getInitialDefaultContacts()

        val contacts = mutableListOf<Contact>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                contacts.add(
                    Contact(
                        id = obj.optString("id"),
                        name = obj.optString("name"),
                        phone = obj.optString("phone"),
                        category = obj.optString("category", "Général")
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return contacts
    }

    fun saveContacts(context: Context, contacts: List<Contact>) {
        val jsonArray = JSONArray()
        for (contact in contacts) {
            val obj = JSONObject().apply {
                put("id", contact.id)
                put("name", contact.name)
                put("phone", contact.phone)
                put("category", contact.category)
            }
            jsonArray.put(obj)
        }
        getPrefs(context).edit().putString(KEY_CONTACTS, jsonArray.toString()).apply()
    }

    fun addContact(context: Context, contact: Contact) {
        val contacts = getContacts(context)
        contacts.add(0, contact)
        saveContacts(context, contacts)
    }

    fun deleteContact(context: Context, contactId: String) {
        val contacts = getContacts(context)
        val filtered = contacts.filterNot { it.id == contactId }
        saveContacts(context, filtered)
    }

    private fun getInitialDefaultContacts(): MutableList<Contact> {
        return mutableListOf(
            Contact(name = "Maman", phone = "20123456", category = "Famille"),
            Contact(name = "Papa", phone = "50987654", category = "Famille"),
            Contact(name = "Contact de Confiance", phone = "98112233", category = "Ami")
        )
    }
}
