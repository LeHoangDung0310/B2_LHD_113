package com.example.bai2ungdung

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bai2ungdung.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai2)

        val edtMaSinhVien113 = findViewById<EditText>(R.id.edtMaSinhVien113)
        val btnNhanVaoDay113 = findViewById<Button>(R.id.btnNhanVaoDay113)

        btnNhanVaoDay113.setOnClickListener {
            val ten113 = edtMaSinhVien113.text.toString()
            if (ten113.isNotEmpty()) {
                Toast.makeText(this, "Xin chào: $ten113", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Vui lòng nhập tên!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}