package com.example.cliniquex.model

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "patients")
class Patient(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var fullName: String = "",
    var birthDate: LocalDate? = null,
    var phone: String = ""
)