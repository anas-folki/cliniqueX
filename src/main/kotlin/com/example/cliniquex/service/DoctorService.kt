package com.example.cliniquex.service

import com.example.cliniquex.model.Doctor
import com.example.cliniquex.repository.DoctorRepository
import org.springframework.stereotype.Service

@Service
class DoctorService(
    private val repository: DoctorRepository
) {
    fun create(doctor: Doctor): Doctor =
        repository.save(doctor)

    fun getAll(): List<Doctor> =
        repository.findAll()

    fun getById(id: Long): Doctor =
        repository.findById(id).orElseThrow {
            NoSuchElementException("Médecin introuvable")
        }
    fun update(id: Long, doctor: Doctor): Doctor {
        val existingDoctor = getById(id)

        existingDoctor.fullName = doctor.fullName
        existingDoctor.specialty = doctor.specialty
        existingDoctor.phone = doctor.phone

        return repository.save(existingDoctor)
    }

    fun delete(id: Long) {
        getById(id)
        repository.deleteById(id)
    }
}