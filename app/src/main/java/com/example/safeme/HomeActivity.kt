package com.example.safeme

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.safeme.utils.ContactsManager
import com.google.android.material.card.MaterialCardView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainHomeLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupNavigation()
        setupSosButton()
    }

    private fun setupNavigation() {
        val cardContacts = findViewById<MaterialCardView>(R.id.cardEmergencyContacts)
        val cardNumbers = findViewById<MaterialCardView>(R.id.cardEmergencyNumbers)
        val cardTips = findViewById<MaterialCardView>(R.id.cardSafetyTips)

        cardContacts.setOnClickListener {
            val intent = Intent(this, EmergencyContactsActivity::class.java)
            startActivity(intent)
        }

        cardNumbers.setOnClickListener {
            val intent = Intent(this, EmergencyNumbersActivity::class.java)
            startActivity(intent)
        }

        cardTips.setOnClickListener {
            val intent = Intent(this, SafetyTipsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupSosButton() {
        val cardSos = findViewById<MaterialCardView>(R.id.cardSosButton)
        cardSos.setOnClickListener {
            showSosActionDialog()
        }
    }

    private fun showSosActionDialog() {
        val contacts = ContactsManager.getContacts(this)
        val firstContact = contacts.firstOrNull()

        val options = mutableListOf<String>()
        val actions = mutableListOf<() -> Unit>()

        if (firstContact != null) {
            options.add("Appeler ${firstContact.name} (${firstContact.phone})")
            actions.add { dialNumber(firstContact.phone) }
        }

        options.add(getString(R.string.sos_call_197))
        actions.add { dialNumber("197") }

        options.add(getString(R.string.sos_call_198))
        actions.add { dialNumber("198") }

        options.add(getString(R.string.sos_call_190))
        actions.add { dialNumber("190") }

        options.add(getString(R.string.sos_view_contacts))
        actions.add {
            val intent = Intent(this, EmergencyContactsActivity::class.java)
            startActivity(intent)
        }

        AlertDialog.Builder(this)
            .setTitle(getString(R.string.sos_dialog_title))
            .setMessage(getString(R.string.sos_dialog_msg))
            .setIcon(R.drawable.ic_emergency)
            .setItems(options.toTypedArray()) { _, which ->
                if (which in actions.indices) {
                    actions[which].invoke()
                }
            }
            .setNegativeButton(getString(R.string.btn_cancel), null)
            .show()
    }

    private fun dialNumber(phone: String) {
        if (phone.isBlank()) {
            Toast.makeText(this, "Numéro invalide", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phone")
        }
        startActivity(intent)
    }
}
