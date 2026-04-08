package com.task.patient_crud.service;

import com.task.patient_crud.dto.request.PatientCreateDTO;
import com.task.patient_crud.entity.Patient;
import com.task.patient_crud.entity.enums.PatientStatus;
import com.task.patient_crud.repository.PatientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getPatients() {
        return patientRepository.findAll();
    }

    public Patient addPatient(PatientCreateDTO patientCreate) {
        LocalDate birthDate = LocalDate.now();
        Patient patient = new Patient(UUID.randomUUID(),patientCreate.getLastName(),  patientCreate.getFirstName(),
                PatientStatus.ACTIVE ,birthDate ,patientCreate.getPatientNumber());
        return patientRepository.save(patient);
    }

    public Void deletePatient(UUID patientId) {
        patientRepository.deleteById(patientId);
        return null;
    }
}
