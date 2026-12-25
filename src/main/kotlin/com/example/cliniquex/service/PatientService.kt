package com.example.cliniquex.service

import com.example.cliniquex.model.Patient
import com.example.cliniquex.repository.PatientRepository
import org.springframework.stereotype.Service

@Service
class PatientService(
    private val repository: PatientRepository
) {
    fun create(patient: Patient): Patient =
        repository.save(patient)

    fun getAll(): List<Patient> =
        repository.findAll()

    fun getById(id: Long): Patient =
        repository.findById(id).orElseThrow {
            NoSuchElementException("Patient introuvable")
        }
    fun update(id: Long, patient: Patient): Patient {
        val existingPatient = getById(id)

        existingPatient.fullName = patient.fullName
        existingPatient.birthDate = patient.birthDate
        existingPatient.phone = patient.phone

        return repository.save(existingPatient)
    }
    fun delete(id: Long) {
        getById(id)
        repository.deleteById(id)
    }
}