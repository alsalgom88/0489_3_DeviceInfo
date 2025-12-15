package com.example.deviceinfo
// Indica el paquet on es troba aquesta classe. Serveix per organitzar el projecte
// i per evitar conflictes entre classes amb noms iguals.


import android.os.Build
// La classe Build permet obtenir informació del dispositiu:
// model, fabricant, versió d’Android, nivell d’API, etc.

import androidx.appcompat.app.AppCompatActivity
// Classe base per a activitats modernes compatibles amb Material Design.

import android.os.Bundle
// Bundle s’utilitza per passar informació entre estats del cicle de vida.

import android.widget.Button
// Per poder accedir i treballar amb widgets de tipus Button.

import android.widget.TextView
// Per poder accedir i modificar textos dins de TextViews.


class MainActivity : AppCompatActivity() {
    // MainActivity és la pantalla principal de l’aplicació.
    // Hereta de AppCompatActivity, que proporciona funcionalitats essencials
    // per treballar amb la interfície d’usuari i el cicle de vida d’una Activity.


    override fun onCreate(savedInstanceState: Bundle?) {
        // onCreate() és el primer mètode que s’executa quan l’activitat es crea.
        // Aquí configurem tot el que la pantalla necessita per funcionar.

        super.onCreate(savedInstanceState)
        // Crida al mètode de la superclasse.
        // És necessari perquè Android inicialitzi l’activitat correctament.


        setContentView(R.layout.activity_main)
        // Assignem quin layout XML farà servir aquesta activitat.
        // En aquest cas: res/layout/activity_main.xml


        // -----------------------------------------------------------
        // 🔹 REFERÈNCIES DELS ELEMENTS DE LA INTERFÍCIE (UI)
        // -----------------------------------------------------------

        // TextView que mostrarà la informació del dispositiu.
        val txtDeviceInfo = findViewById<TextView>(R.id.txtDeviceInfo)

        // Botó que, quan es premi, actualitzarà la informació del dispositiu.
        val btnShowInfo = findViewById<Button>(R.id.btnShowInfo)


        // -----------------------------------------------------------
        // 🔹 ACCIÓ DEL BOTÓ "Mostrar informació"
        // -----------------------------------------------------------

        btnShowInfo.setOnClickListener {
            // Aquesta funció s’executa quan l’usuari prem el botó.


            // ------------------------------------------------------
            // 🔸 Construcció del text amb les dades del dispositiu
            // ------------------------------------------------------
            // Utilitzem un text multilínia amb triple cometa (""" ... """),
            // que ens permet escriure diverses línies de manera llegible.

            val info = """
                📱 ${getString(R.string.label_model)}: ${Build.MODEL}
                🏭 ${getString(R.string.label_brand)}: ${Build.MANUFACTURER}
                ⚙️ ${getString(R.string.label_android_version)}: ${Build.VERSION.RELEASE}
                🧩 ${getString(R.string.label_api_level)}: ${Build.VERSION.SDK_INT}
            """.trimIndent()

            /*
                ✨ Explicació de cada part:

                - getString(R.string.label_model) → obté el text del fitxer strings.xml
                  segons l’idioma del dispositiu (ex.: “Model”, “Modelo”, “Model”).

                - Build.MODEL → model del dispositiu (ex.: Pixel 7, SM-A52F).

                - Build.MANUFACTURER → fabricant (Google, Samsung, Xiaomi...).

                - Build.VERSION.RELEASE → versió d’Android (12, 13, 14…).

                - Build.VERSION.SDK_INT → nivell d’API (31, 32, 33…).

                - trimIndent() → elimina la indentació extra del text multilínia.
            */


            // ------------------------------------------------------
            // 🔸 MOSTRAR LA INFORMACIÓ EN PANTALLA
            // ------------------------------------------------------
            txtDeviceInfo.text = info
            // Actualitzem el TextView amb la cadena generada.
            // La UI es redibuixa automàticament amb el nou text.
        }
    }
}
