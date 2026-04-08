package com.task.patient_crud.mapper;

import com.task.patient_crud.dto.response.PatientDTO;
import com.task.patient_crud.entity.Patient;

public interface PatientMapper {

    PatientDTO toDTO(Patient patient);

    Patient toEntity(PatientDTO patientDTO);
}
