package com.example.lab5

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editName: EditText = findViewById(R.id.editName)
        val editAge: EditText = findViewById(R.id.editAge)
        val genderGroup: RadioGroup = findViewById(R.id.genderGroup)
        val checkSport: CheckBox = findViewById(R.id.checkSport)
        val checkMusic: CheckBox = findViewById(R.id.checkMusic)
        val checkProgramming: CheckBox = findViewById(R.id.checkProgramming)
        val btnSubmit: Button = findViewById(R.id.btnSubmit)
        val textResult: TextView = findViewById(R.id.textResult)

        btnSubmit.setOnClickListener {
            val name = editName.text.toString()
            val age = editAge.text.toString()

            val gender = when (genderGroup.checkedRadioButtonId) {
                R.id.radioMale -> "Мужской"
                R.id.radioFemale -> "Женский"
                else -> "Не указан"
            }

            val interests = mutableListOf<String>()
            if (checkSport.isChecked) interests.add("Спорт")
            if (checkMusic.isChecked) interests.add("Музыка")
            if (checkProgramming.isChecked) interests.add("Программирование")

            val result = """
                Имя: $name
                Возраст: $age
                Пол: $gender
                Интересы: ${if (interests.isEmpty()) "Нет" else interests.joinToString(", ")}
            """.trimIndent()

            textResult.text = result
        }
    }
}