package com.aliahmad.firebaseintegration

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        lateinit var mAuth: FirebaseAuth

        super.onCreate(savedInstanceState)

        mAuth= FirebaseAuth.getInstance()

        enableEdgeToEdge()
        setContentView(R.layout.activity_home)


        var logout_btn=findViewById<Button>(R.id.logout_btn)

        logout_btn.setOnClickListener {
            mAuth.signOut()

            var intent=Intent(this, SignUp::class.java)
            startActivity(intent)
        }

    }
}