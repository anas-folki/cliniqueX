package com.example.cliniquex.controller

import com.example.cliniquex.model.Doctor
import com.example.cliniquex.service.DoctorService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/doctors")
class DoctorController(
    private val doctorService: DoctorService
) {
    @PostMapping
    fun create(@RequestBody doctor: Doctor): Doctor =
        doctorService.create(doctor)

    @GetMapping
    fun getAll(): List<Doctor> =
        doctorService.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Doctor =
        doctorService.getById(id)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody doctor: Doctor
    ): Doctor =
        doctorService.update(id, doctor)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) {
        doctorService.delete(id)
    }
}
