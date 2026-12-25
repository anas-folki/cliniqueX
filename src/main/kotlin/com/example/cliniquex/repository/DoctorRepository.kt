package com.example.cliniquex.repository

import com.example.cliniquex.model.Doctor
import org.springframework.data.jpa.repository.JpaRepository

interface DoctorRepository : JpaRepository<Doctor, Long>