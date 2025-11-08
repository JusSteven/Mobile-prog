package com.example.signuppage

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class LandingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This line connects this Kotlin class to the activity_landing.xml layout file
        setContentView(R.layout.activity_landing)
    }
}
