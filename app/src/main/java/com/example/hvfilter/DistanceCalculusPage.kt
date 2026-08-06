package com.example.hvfilter

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DistanceCalculusPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distance_calculus_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val structuresGoing = resources.getStringArray(R.array.estruturas_ida)
        val structuresComing = resources.getStringArray(R.array.estruturas_volta)

        val arrayAdapterGoing = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, structuresGoing)
        val arrayAdapterComing = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, structuresComing)

        val selectorGoing = findViewById<AutoCompleteTextView>(R.id.selectorStructure01)
        selectorGoing.setAdapter(arrayAdapterGoing)

        // Se houver um segundo AutoCompleteTextView para "volta", troque o ID abaixo pelo correto:
        val selectorComing = findViewById<AutoCompleteTextView>(R.id.selectorStructre02)
        selectorComing.setAdapter(arrayAdapterComing)

    }
}