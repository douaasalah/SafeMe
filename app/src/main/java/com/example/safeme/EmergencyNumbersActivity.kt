package com.example.safeme

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.safeme.adapters.EmergencyNumberAdapter
import com.example.safeme.models.EmergencyNumber
import com.google.android.material.appbar.MaterialToolbar

class EmergencyNumbersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_emergency_numbers)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarNumbers)
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.toolbarNumbers)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, systemBars.top, 0, 0)
            insets
        }

        val rvEmergencyNumbers = findViewById<RecyclerView>(R.id.rvEmergencyNumbers)
        val numbers = getTunisiaEmergencyNumbersList()

        val adapter = EmergencyNumberAdapter(numbers) { item ->
            callNumber(item.number)
        }

        rvEmergencyNumbers.layoutManager = LinearLayoutManager(this)
        rvEmergencyNumbers.adapter = adapter
    }

    private fun getTunisiaEmergencyNumbersList(): List<EmergencyNumber> {
        return listOf(
            EmergencyNumber(
                title = "Police Secours",
                number = "197",
                description = "Urgence sécurité, vols, agressions et infractions en zone urbaine.",
                iconResId = R.drawable.ic_police,
                category = "Police",
                badgeColorResId = R.color.accent_blue
            ),
            EmergencyNumber(
                title = "Protection Civile (Pompiers)",
                number = "198",
                description = "Incendies, secours routiers, fuites de gaz et catastrophes.",
                iconResId = R.drawable.ic_firefighter,
                category = "Pompiers",
                badgeColorResId = R.color.accent_orange
            ),
            EmergencyNumber(
                title = "SAMU (Urgences Médicales)",
                number = "190",
                description = "Service d\'Aide Médicale Urgente pour urgences graves et malaises.",
                iconResId = R.drawable.ic_ambulance,
                category = "Santé",
                badgeColorResId = R.color.primary_red
            ),
            EmergencyNumber(
                title = "Garde Nationale",
                number = "193",
                description = "Sécurité routière et urgences hors agglomérations.",
                iconResId = R.drawable.ic_shield,
                category = "Sécurité",
                badgeColorResId = R.color.accent_blue
            ),
            EmergencyNumber(
                title = "Garde Nationale Maritime",
                number = "194",
                description = "Secours et sécurité en mer ou sur le littoral.",
                iconResId = R.drawable.ic_info,
                category = "Maritime",
                badgeColorResId = R.color.accent_blue
            ),
            EmergencyNumber(
                title = "SOS Enfance & Danger",
                number = "1809",
                description = "Assistance psychologique et écoute d\'urgence.",
                iconResId = R.drawable.ic_info,
                category = "Assistance",
                badgeColorResId = R.color.accent_green
            ),
            EmergencyNumber(
                title = "Centre Antipoison (CAMU)",
                number = "71335500",
                description = "Urgences toxicologiques et empoisonnements.",
                iconResId = R.drawable.ic_info,
                category = "Toxicologie",
                badgeColorResId = R.color.primary_red
            )
        )
    }

    private fun callNumber(phone: String) {
        val cleanNumber = phone.replace(" ", "").replace("/", "")
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$cleanNumber")
        }
        startActivity(intent)
    }
}
