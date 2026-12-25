package com.example.cliniquex.repository

import com.example.cliniquex.model.Patient
import org.springframework.data.jpa.repository.JpaRepository

interface PatientRepository : JpaRepository<Patient, Long>