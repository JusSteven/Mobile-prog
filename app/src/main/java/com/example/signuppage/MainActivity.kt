package com.example.signuppage

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import android.content.Intent


class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val usernameInput = findViewById<EditText>(R.id.username_input)
        val emailInput = findViewById<EditText>(R.id.Email_input)
        val passwordInput = findViewById<EditText>(R.id.password_input)
        val signupButton = findViewById<Button>(R.id.signup_btn)
        val loginButton = findViewById<Button>(R.id.login_btn)


        loginButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                val loginSuccess = db.checkUser(email, password)
                if (loginSuccess) {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                    Log.i("MainActivity", "Login Successful for email: $email")

                    //   takes you to the landing page
                    val intent = Intent(this, LandingActivity::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this,
                        "Login Failed. Invalid email or password.",
                        Toast.LENGTH_SHORT
                    ).show()


                }
            } else {
                Toast.makeText(
                    this,
                    "Please enter both email and password to log in.",
                    Toast.LENGTH_SHORT
                ).show()
            }


        }

        // Add a listener for the sign-up button as well
        signupButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()

            // Username is required for sign-up, but not for login
            if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                val signupSuccess = db.addUser(username, email, password)
                if (signupSuccess) {
                    Toast.makeText(
                        this,
                        "Sign-up successful! You can now log in.",
                        Toast.LENGTH_SHORT
                    ).show()
                    // You can clear the fields here if you want
                    usernameInput.text.clear()
                    emailInput.text.clear()
                    passwordInput.text.clear()
                } else {
                    Toast.makeText(
                        this,
                        "Sign-up failed. Username or email may already exist.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } else {
                Toast.makeText(this, "Please fill all fields to sign up.", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
}
