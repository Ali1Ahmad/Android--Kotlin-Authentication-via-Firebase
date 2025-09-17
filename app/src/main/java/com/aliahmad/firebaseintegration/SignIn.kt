package com.aliahmad.firebaseintegration

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        lateinit var mAuth: FirebaseAuth

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mAuth= FirebaseAuth.getInstance()

        setContentView(R.layout.activity_sign_in)
        var email=findViewById<EditText>(R.id.email)
        var password=findViewById<EditText>(R.id.password)
        var signupbtn=findViewById<Button>(R.id.submit_btn)

        signupbtn.setOnClickListener {
            var ema=email.text.toString()
            var pass=password.text.toString()

            mAuth.signInWithEmailAndPassword(ema,pass)
                .addOnCompleteListener {
                    if (it.isSuccessful())
                    {
                        var intent=Intent(this,Home::class.java)
                        startActivity(intent)
                        finish()
                    }
                    else
                    {
                        var msg= it.exception?.localizedMessage
                        email.error=msg.toString()
                    }
                }
        }

        var gotosignin_btn=findViewById<TextView>(R.id.gotosignin_btn)

        gotosignin_btn.setOnClickListener {
            val intent= Intent(this, SignIn::class.java)
            startActivity(intent)
            finish()
        }



    }
}