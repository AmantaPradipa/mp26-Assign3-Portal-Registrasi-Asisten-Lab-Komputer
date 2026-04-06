package com.mp26.portal_registrasi_asisten_lab_komputer

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvName = findViewById<TextView>(R.id.tvProfileName)
        val tvNim = findViewById<TextView>(R.id.tvProfileNim)
        val tvProgram = findViewById<TextView>(R.id.tvProfileProgram)
        val tvGender = findViewById<TextView>(R.id.tvProfileGender)
        val tvHobbies = findViewById<TextView>(R.id.tvProfileHobbies)

        // Menerima data dari Intent
        val student = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("EXTRA_STUDENT", Student::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_STUDENT")
        }

        // Menampilkan data ke TextView
        if (student != null) {
            tvName.text = student.name
            tvNim.text = "NIM: ${student.nim}"
            tvProgram.text = "Prodi: ${student.studyProgram}"
            tvGender.text = "Gender: ${student.gender}"

            val hobbiesStr = student.hobbies.joinToString(", ")
            tvHobbies.text = "Hobi: $hobbiesStr"
        }
    }
}

