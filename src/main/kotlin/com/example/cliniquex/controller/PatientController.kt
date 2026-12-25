package com.example.cliniquex.controller

import com.example.cliniquex.model.Patient
import com.example.cliniquex.service.PatientService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/patients")
class PatientController(
    private val patientService: PatientService
) {
    @PostMapping
    fun create(@RequestBody patient: Patient): Patient =
        patientService.create(patient)

    @GetMapping
    fun getAll(): List<Patient> =
        patientService.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Patient =
        patientService.getById(id)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody patient: Patient
    ): Patient =
        patientService.update(id, patient)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) {
        patientService.delete(id)
    }
}