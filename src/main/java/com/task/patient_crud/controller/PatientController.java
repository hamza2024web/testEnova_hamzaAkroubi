package com.task.patient_crud.controller;

import com.task.patient_crud.dto.request.PatientCreateDTO;
import com.task.patient_crud.dto.response.PatientDTO;
import com.task.patient_crud.entity.Patient;
import com.task.patient_crud.mapper.PatientMapper;
import com.task.patient_crud.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

    private final PatientService patientService;
    private final PatientMapper patientMapper;

    public PatientController(PatientService patientService, PatientMapper patientMapper) {
        this.patientService = patientService;
        this.patientMapper = patientMapper;
    }

    @GetMapping
    public ResponseEntity<List<PatientDTO>> getPatients() {
        List<PatientDTO> patientDTO = patientService.getPatients().stream()
                .map(patientMapper::toDTO)
                .toList();

        return ResponseEntity.ok(patientDTO);
    }

    @PostMapping("/add")
    public ResponseEntity<PatientDTO> addPatient(@RequestBody PatientCreateDTO patientCreateDTO) {
        Patient patientCreated = patientService.addPatient(patientCreateDTO);

        PatientDTO patient = patientMapper.toDTO(patientCreated);

        return ResponseEntity.status(201).body(patient);
    }

    @DeleteMapping("/delete/{id}")
    public Void deletePatient(@RequestParam UUID patientId) {
        return patientService.deletePatient(patientId);
    }
}
