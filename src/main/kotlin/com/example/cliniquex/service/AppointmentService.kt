package com.example.cliniquex.service

import com.example.cliniquex.model.Appointment
import com.example.cliniquex.model.AppointmentStatus
import com.example.cliniquex.repository.*
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import org.springframework.http.HttpStatus

@Service
class AppointmentService(
    private val repository: AppointmentRepository,
    private val patientRepository: PatientRepository,
    private val doctorRepository: DoctorRepository
) {
    fun create(appointment: Appointment): Appointment {
        if (!patientRepository.existsById(appointment.patientId))
            throw ResponseStatusException(
                HttpStatus.NOT_FOUND, "Patient introuvable"
            )

        if (!doctorRepository.existsById(appointment.doctorId))
            throw ResponseStatusException(
                HttpStatus.NOT_FOUND, "Médecin introuvable"
            )

        if (appointment.appointmentDateTime == null)
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Date obligatoire"
            )

        appointment.id = null
        appointment.status = AppointmentStatus.SCHEDULED
        return repository.save(appointment)
    }

    fun getAll(): List<Appointment> =
        repository.findAll()
    fun search(
        patientId: Long?,
        doctorId: Long?,
        date: java.time.LocalDate?,
        status: AppointmentStatus?
    ): List<Appointment> =
        repository.findAll().filter { appointment ->
            (patientId == null || appointment.patientId == patientId) &&
                    (doctorId == null || appointment.doctorId == doctorId) &&
                    (date == null || appointment.appointmentDateTime?.toLocalDate() == date) &&
                    (status == null || appointment.status == status)
        }

    fun getById(id: Long): Appointment =
        repository.findById(id).orElseThrow {
            ResponseStatusException(
                HttpStatus.NOT_FOUND, "Rendez-vous introuvable"
            )
        }
    fun update(id: Long, appointment: Appointment): Appointment {
        val existingAppointment = getById(id)

        if (!patientRepository.existsById(appointment.patientId)) {
            throw ResponseStatusException(
                HttpStatus.NOT_FOUND, "Patient introuvable"
            )
        }

        if (!doctorRepository.existsById(appointment.doctorId)) {
            throw ResponseStatusException(
                HttpStatus.NOT_FOUND, "Médecin introuvable"
            )
        }

        if (appointment.appointmentDateTime == null) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Date obligatoire"
            )
        }

        existingAppointment.appointmentDateTime = appointment.appointmentDateTime
        existingAppointment.reason = appointment.reason
        existingAppointment.status = appointment.status
        existingAppointment.patientId = appointment.patientId
        existingAppointment.doctorId = appointment.doctorId

        return repository.save(existingAppointment)
    }

    fun cancel(id: Long): Appointment {
        val appointment = getById(id)
        appointment.status = AppointmentStatus.CANCELLED
        return repository.save(appointment)
    }
}