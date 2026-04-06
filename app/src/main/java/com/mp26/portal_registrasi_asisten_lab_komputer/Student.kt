package com.mp26.portal_registrasi_asisten_lab_komputer

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Student(
    val name: String,
    val nim: String,
    val studyProgram: String,
    val gender: String,
    val hobbies: List<String>
) : Parcelable

