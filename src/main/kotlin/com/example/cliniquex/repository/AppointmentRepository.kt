package com.example.cliniquex.repository

import com.example.cliniquex.model.Appointment
import org.springframework.data.jpa.repository.JpaRepository

interface AppointmentRepository : JpaRepository<Appointment, Long>