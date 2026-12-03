package com.example.safeme.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.safeme.R
import com.example.safeme.models.Contact
import com.google.android.material.button.MaterialButton

class ContactAdapter(
    private var contacts: List<Contact>,
    private val onCallClick: (Contact) -> Unit,
    private val onDeleteClick: (Contact) -> Unit
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAvatarInitial: TextView = itemView.findViewById(R.id.tvAvatarInitial)
        val tvContactName: TextView = itemView.findViewById(R.id.tvContactName)
        val tvContactPhone: TextView = itemView.findViewById(R.id.tvContactPhone)
        val tvContactCategory: TextView = itemView.findViewById(R.id.tvContactCategory)
        val btnCallContact: MaterialButton = itemView.findViewById(R.id.btnCallContact)
        val btnDeleteContact: MaterialButton = itemView.findViewById(R.id.btnDeleteContact)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        holder.tvContactName.text = contact.name
        holder.tvContactPhone.text = contact.phone
        holder.tvContactCategory.text = contact.category

        val initial = if (contact.name.isNotBlank()) contact.name.trim().first().uppercaseChar().toString() else "?"
        holder.tvAvatarInitial.text = initial

        holder.btnCallContact.setOnClickListener { onCallClick(contact) }
        holder.btnDeleteContact.setOnClickListener { onDeleteClick(contact) }
    }

    override fun getItemCount(): Int = contacts.size

    fun updateContacts(newContacts: List<Contact>) {
        contacts = newContacts
        notifyDataSetChanged()
    }
}
