package com.example.safeme

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.safeme.adapters.ContactAdapter
import com.example.safeme.models.Contact
import com.example.safeme.utils.ContactsManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class EmergencyContactsActivity : AppCompatActivity() {

    private lateinit var rvContacts: RecyclerView
    private lateinit var layoutEmptyState: LinearLayout
    private lateinit var contactAdapter: ContactAdapter
    private var contactsList = mutableListOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_emergency_contacts)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarContacts)
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.toolbarContacts)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, systemBars.top, 0, 0)
            insets
        }

        rvContacts = findViewById(R.id.rvContacts)
        layoutEmptyState = findViewById(R.id.layoutEmptyState)

        setupRecyclerView()
        loadContacts()

        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAddContact)
        fabAdd.setOnClickListener {
            showAddContactDialog()
        }
    }

    private fun setupRecyclerView() {
        contactAdapter = ContactAdapter(
            contacts = contactsList,
            onCallClick = { contact -> callContact(contact) },
            onDeleteClick = { contact -> confirmDeleteContact(contact) }
        )
        rvContacts.layoutManager = LinearLayoutManager(this)
        rvContacts.adapter = contactAdapter
    }

    private fun loadContacts() {
        contactsList = ContactsManager.getContacts(this)
        contactAdapter.updateContacts(contactsList)
        updateEmptyState()
    }

    private fun updateEmptyState() {
        if (contactsList.isEmpty()) {
            layoutEmptyState.visibility = View.VISIBLE
            rvContacts.visibility = View.GONE
        } else {
            layoutEmptyState.visibility = View.GONE
            rvContacts.visibility = View.VISIBLE
        }
    }

    private fun showAddContactDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null)
        val etName = dialogView.findViewById<TextInputEditText>(R.id.etContactName)
        val etPhone = dialogView.findViewById<TextInputEditText>(R.id.etContactPhone)
        val etCategory = dialogView.findViewById<TextInputEditText>(R.id.etContactCategory)

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton(getString(R.string.btn_save)) { _, _ ->
                val name = etName.text.toString().trim()
                val phone = etPhone.text.toString().trim()
                val category = etCategory.text.toString().trim().ifEmpty { "Général" }

                if (name.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(this, getString(R.string.fill_required_fields), Toast.LENGTH_SHORT).show()
                } else {
                    val newContact = Contact(name = name, phone = phone, category = category)
                    ContactsManager.addContact(this, newContact)
                    loadContacts()
                    Toast.makeText(this, getString(R.string.contact_added), Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton(getString(R.string.btn_cancel), null)
            .show()
    }

    private fun callContact(contact: Contact) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:${contact.phone}")
        }
        startActivity(intent)
    }

    private fun confirmDeleteContact(contact: Contact) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.confirm_delete_title))
            .setMessage(getString(R.string.confirm_delete_msg))
            .setPositiveButton(getString(R.string.btn_delete)) { _, _ ->
                ContactsManager.deleteContact(this, contact.id)
                loadContacts()
                Toast.makeText(this, getString(R.string.contact_deleted), Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(getString(R.string.btn_cancel), null)
            .show()
    }
}
