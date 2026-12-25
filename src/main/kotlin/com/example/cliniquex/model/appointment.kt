package com.example.cliniquex.model



import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "appointments")
class Appointment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var appointmentDateTime: LocalDateTime? = null,
    var reason: String = "",

    @Enumerated(EnumType.STRING)
    var status: AppointmentStatus = AppointmentStatus.SCHEDULED,

    var patientId: Long = 0,
    var doctorId: Long = 0
)