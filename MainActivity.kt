package com.example.checkboxdemo

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cbPizza = findViewById<CheckBox>(R.id.cbPizza)
        val cbBurger = findViewById<CheckBox>(R.id.cbBurger)
        val cbCoffee = findViewById<CheckBox>(R.id.cbCoffee)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

        btnCalculate.setOnClickListener {
            var total = 0

            if (cbPizza.isChecked) {
                total += 150
            }
            if (cbBurger.isChecked) {
                total += 120
            }
            if (cbCoffee.isChecked) {
                total += 80
            }

            Toast.makeText(this, "Total Bill = ₹$total", Toast.LENGTH_LONG).show()
        }
    }
}
