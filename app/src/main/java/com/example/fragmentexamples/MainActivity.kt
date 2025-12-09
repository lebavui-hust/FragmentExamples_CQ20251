package com.example.fragmentexamples

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var blueFragment: BlueFragment
    lateinit var redFragment: RedFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        blueFragment = BlueFragment()
        redFragment = RedFragment.newInstance("Hello", "World")
        supportFragmentManager.beginTransaction()
            .add(R.id.container1, blueFragment)
            .add(R.id.container2, redFragment)
            .commit()
    }

    fun updateContentFragment(s: String) {
        redFragment.updateContent(s)
    }
}