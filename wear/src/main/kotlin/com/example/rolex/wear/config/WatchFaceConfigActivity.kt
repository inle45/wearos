package com.example.rolex.wear.config

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.Toast

class WatchFaceConfigActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(android.R.layout.list_content)

        Toast.makeText(this, "Watch Face Configuration", Toast.LENGTH_SHORT).show()
    }
}
