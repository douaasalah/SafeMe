package com.example.safeme

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.safeme.adapters.SafetyTipAdapter
import com.example.safeme.models.SafetyTip
import com.google.android.material.appbar.MaterialToolbar

class SafetyTipsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_safety_tips)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarTips)
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.toolbarTips)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, systemBars.top, 0, 0)
            insets
        }

        val rvSafetyTips = findViewById<RecyclerView>(R.id.rvSafetyTips)
        val tips = getSafetyTipsList()

        val adapter = SafetyTipAdapter(tips)
        rvSafetyTips.layoutManager = LinearLayoutManager(this)
        rvSafetyTips.adapter = adapter
    }

    private fun getSafetyTipsList(): List<SafetyTip> {
        return listOf(
            SafetyTip(
                title = "Accident de la Route : Règle P.A.S",
                category = "Circulation & Route",
                summary = "Les 3 réflexes fondamentaux pour intervenir sans vous mettre en danger.",
                steps = listOf(
                    "PROTÉGER : Allumer les feux de détresse, mettre le gilet de sécurité et baliser la zone de l'accident.",
                    "ALERTER : Appeler immédiatement le SAMU (190) ou la Protection Civile (198) en précisant le lieu exact et le nombre de blessés.",
                    "SECOURIR : Ne pas déplacer un blessé sauf en cas de danger imminent (feu ou noyade). Parler à la victime pour la rassurer."
                ),
                iconResId = R.drawable.ic_emergency,
                isUrgent = true
            ),
            SafetyTip(
                title = "En cas d'Incendie ou de Fumée",
                category = "Incendie",
                summary = "Consignes d'évacuation immédiate en cas de départ de feu.",
                steps = listOf(
                    "Alerter les occupants du bâtiment et appeler la Protection Civile (198).",
                    "Fermer la porte de la pièce en feu pour contenir la propagation des flammes.",
                    "En cas de fumée, se baisser près du sol (l'air y est plus respirable et moins toxique).",
                    "Ne jamais emprunter les ascenseurs, utiliser exclusivement les escaliers d'urgence."
                ),
                iconResId = R.drawable.ic_firefighter,
                isUrgent = true
            ),
            SafetyTip(
                title = "Arrêt Cardiaque & Malaise Grave",
                category = "Premiers Secours",
                summary = "Gestes qui sauvent en attendant l'arrivée du SAMU (190).",
                steps = listOf(
                    "Vérifier la conscience de la victime (poser des questions simples) et sa respiration.",
                    "Si la personne ne répond pas et ne respire plus : Appeler immédiatement le SAMU (190).",
                    "Commencer les compressions thoraciques au centre de la poitrine (100 à 120 par minute).",
                    "Demander un Défibrillateur Automatisé Externe (DAE) si disponible à proximité."
                ),
                iconResId = R.drawable.ic_ambulance,
                isUrgent = true
            ),
            SafetyTip(
                title = "Agression ou Danger en Public",
                category = "Sécurité Personnelle",
                summary = "Comment réagir efficacement face à une situation menaçante.",
                steps = listOf(
                    "Rester calme et éviter les escalades verbales ou physiques.",
                    "Se diriger rapidement vers un lieu public fréquenté et bien éclairé.",
                    "Attirer l'attention en criant 'Aide !' pour faire réagir les personnes autour.",
                    "Appeler la Police Secours (197) ou la Garde Nationale (193) dès que vous êtes en sécurité."
                ),
                iconResId = R.drawable.ic_shield,
                isUrgent = false
            ),
            SafetyTip(
                title = "Risques Majeurs & Catastrophes",
                category = "Prévention",
                summary = "Attitude à adopter lors de phénomènes météo extrêmes ou secousses.",
                steps = listOf(
                    "Inondation : Ne pas s'engager sur une voie inondée et rejoindre les points hauts.",
                    "Séisme : S'abriter sous une table solide ou dans un angle de mur, loin des vitres.",
                    "Ecouter les consignes des autorités sur les canaux d'information officiels."
                ),
                iconResId = R.drawable.ic_info,
                isUrgent = false
            )
        )
    }
}
