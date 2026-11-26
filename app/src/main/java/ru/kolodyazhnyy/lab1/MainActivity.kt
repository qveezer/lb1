package ru.kolodyazhnyy.lab1

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим элементы по их ID из XML
        val textView = findViewById<TextView>(R.id.textView)
        val imageButton = findViewById<ImageButton>(R.id.imageButton)
        val editText = findViewById<EditText>(R.id.editTextText)

        // Обработка нажатия на кнопку
        imageButton.setOnClickListener {
            if (editText.text.isEmpty()) {
                textView.text = "Hello, friend!"
            } else {
                textView.text = "Hello, " + editText.text
            }
        }
    }
}