package com.example.cliniquex.controller
import com.example.cliniquex.model.AppointmentStatus
import com.example.cliniquex.model.Appointment
import com.example.cliniquex.service.AppointmentService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/appointments")
class AppointmentController(
    private val appointmentService: AppointmentService
) {
    @PostMapping
    fun create(@RequestBody appointment: Appointment): Appointment =
        appointmentService.create(appointment)

    @GetMapping
    fun search(
        @RequestParam(required = false) patientId: Long?,
        @RequestParam(required = false) doctorId: Long?,
        @RequestParam(required = false) date: java.time.LocalDate?,
        @RequestParam(required = false) status: AppointmentStatus?
    ): List<Appointment> =
        appointmentService.search(patientId, doctorId, date, status)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Appointment =
        appointmentService.getById(id)
    @PutMapping("/{id}")

    fun update(
        @PathVariable id: Long,
        @RequestBody appointment: Appointment
    ): Appointment =
        appointmentService.update(id, appointment)

    @PutMapping("/{id}/cancel")
    fun cancel(@PathVariable id: Long): Appointment =
        appointmentService.cancel(id)
}