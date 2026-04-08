package com.task.patient_crud.entity;

import com.task.patient_crud.entity.enums.PatientStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "patients")
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String LastName;

    private String firstName;

    private PatientStatus patientStatus;

    private LocalDate birthDay;

    @Column(unique = true , nullable = false)
    private String patientNumber;



}
