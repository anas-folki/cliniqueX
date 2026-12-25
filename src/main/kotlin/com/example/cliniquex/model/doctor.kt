package com.example.cliniquex.model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "doctors")
class Doctor(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var fullName: String = "",
    var specialty: String = "",
    var phone: String = "",

    @get:JsonIgnore
    @OneToMany(mappedBy = "doctor")
    var appointments: MutableList<Appointment> = mutableListOf()
)