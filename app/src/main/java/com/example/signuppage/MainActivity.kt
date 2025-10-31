package com.example.signuppage

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        setContentView(R.layout.activity_main)


        val usernameInput = findViewById<EditText>(R.id.username_input)
        val emailInput = findViewById<EditText>(R.id.Email_input)
        val passwordInput = findViewById<EditText>(R.id.password_input)
        val signupButton = findViewById<Button>(R.id.signup_btn)
        val loginButton = findViewById<Button>(R.id.login_btn)


        loginButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            Log.i(
                "LoginButtonClick",
                "Logged in with: Username: $username, Email: $email, Password: $password"
            )
            val intent = Intent(this, LandingActivity::class.java)
            startActivity(intent)
        }

        // Add a listener for the sign-up button as well
        signupButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            Log.i(
                "SignupButtonClick",
                "Signed up with: Username: $username, Email: $email, Password: $password"
            )
            val intent = Intent(this, LandingActivity::class.java)
            startActivity(intent)
        }

    }

}
