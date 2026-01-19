package com.example.lr_8_2

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isAuthorized = false
    private val correctPin = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAd = findViewById<Button>(R.id.btnAd)

        btnAd.setOnClickListener {
            startActivity(Intent(this, AdActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()

        if (!isAuthorized) {
            showPinDialog()
        }
    }

    override fun onPause() {
        super.onPause()
        isAuthorized = false
    }

    private fun showPinDialog() {
        val pinInput = EditText(this)
        pinInput.inputType =
            InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_VARIATION_PASSWORD

        AlertDialog.Builder(this)
            .setTitle("Введіть PIN-код")
            .setView(pinInput)
            .setCancelable(false)
            .setPositiveButton("OK") { _, _ ->
                if (pinInput.text.toString() == correctPin) {
                    isAuthorized = true
                } else {
                    Toast.makeText(this, "Невірний PIN", Toast.LENGTH_SHORT).show()
                    showPinDialog()
                }
            }
            .show()
    }
}