package com.example.fragmentexamples

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.button_add).setOnClickListener {
            val greenFragment = GreenFragment()
            supportFragmentManager.beginTransaction()
                .add(R.id.container, greenFragment, "GREEN")
                .addToBackStack("GREEN")
                .commit()
        }

        findViewById<Button>(R.id.button_replace).setOnClickListener {
            val greenFragment = GreenFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, greenFragment,"GREEN")
                .addToBackStack("GREEN")
                .commit()
        }

        findViewById<Button>(R.id.button_remove).setOnClickListener {
            val fragment = supportFragmentManager.findFragmentByTag("GREEN")

            fragment?.apply {
                supportFragmentManager.beginTransaction()
                    .remove(fragment)
                    .commit()
            }
        }
    }
}