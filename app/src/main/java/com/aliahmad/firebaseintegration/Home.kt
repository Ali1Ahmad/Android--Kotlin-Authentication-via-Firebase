package com.aliahmad.firebaseintegration

import android.content.Intent
import android.os.Bundle
import android.renderscript.Sampler
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener



class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        lateinit var mAuth: FirebaseAuth

        super.onCreate(savedInstanceState)

        mAuth= FirebaseAuth.getInstance()

        enableEdgeToEdge()
        setContentView(R.layout.activity_home)


        var logout_btn=findViewById<Button>(R.id.logout_btn)

        var tv=findViewById<TextView>(R.id.tv)
        var et=findViewById<EditText>(R.id.et)
        var save_btn=findViewById<TextView>(R.id.save_btn)
        var db= FirebaseDatabase.getInstance()
        var ref=db.getReference("message")

        ref.addValueEventListener(object: ValueEventListener
        {
            override fun onDataChange(snapshot: DataSnapshot) {
                var value=snapshot.getValue(String::class.java)
                tv.text=value.toString()

            }

            override fun onCancelled(error: DatabaseError) {
                tv.text= error.message.toString()
            }
        })

        logout_btn.setOnClickListener {
            mAuth.signOut()

            var intent=Intent(this, SignUp::class.java)
            startActivity(intent)
        }

        save_btn.setOnClickListener {

            var db= FirebaseDatabase.getInstance()
            var ref=db.getReference("dataarray").push()

            var data= MyData(et.text.toString(),"22","Islamabad")
            ref.setValue(data)
        }

    }
}