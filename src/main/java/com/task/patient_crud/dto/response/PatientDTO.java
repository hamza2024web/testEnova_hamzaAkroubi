package com.task.patient_crud.dto.response;

import com.task.patient_crud.entity.enums.PatientStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {

    private UUID patientId;

    private String firstName;

    private String lastName;

    private PatientStatus status;

    private LocalDate birthDay;

}
