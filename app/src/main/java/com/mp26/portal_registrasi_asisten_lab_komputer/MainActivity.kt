package com.mp26.portal_registrasi_asisten_lab_komputer

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinnerStudyProgram = findViewById<Spinner>(R.id.spinnerStudyProgram)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
        val cbPhotography = findViewById<CheckBox>(R.id.cbPhotography)
        val cbGaming = findViewById<CheckBox>(R.id.cbGaming)
        val btnShowProfile = findViewById<Button>(R.id.btnShowProfile)

        btnShowProfile.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val nim = etNim.text.toString().trim()
            val studyProgram = spinnerStudyProgram.selectedItem.toString()

            // Validasi Input (Wajib diisi)
            if (name.isEmpty()) {
                etFullName.error = "Nama tidak boleh kosong"
                return@setOnClickListener
            }
            if (nim.isEmpty()) {
                etNim.error = "NIM tidak boleh kosong"
                return@setOnClickListener
            }

            // Mendapatkan data Jenis Kelamin
            val selectedGenderId = rgGender.checkedRadioButtonId
            val radioButton = findViewById<RadioButton>(selectedGenderId)
            val gender = if (radioButton != null) radioButton.text.toString() else "Laki-laki"

            // Mendapatkan data Hobi
            val hobbies = mutableListOf<String>()
            if (cbCoding.isChecked) hobbies.add("Coding")
            if (cbPhotography.isChecked) hobbies.add("Fotografi")
            if (cbGaming.isChecked) hobbies.add("Gaming")

            if (hobbies.isEmpty()) hobbies.add("Tidak ada hobi yang dipilih")

            // Membungkus data ke dalam Parcelable Object
            val studentData = Student(name, nim, studyProgram, gender, hobbies)

            // Mengirim data menggunakan Explicit Intent
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("EXTRA_STUDENT", studentData)
            startActivity(intent)
        }
    }
}