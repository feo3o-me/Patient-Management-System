/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.feo3o.patient_management.service;

import com.feo3o.patient_management.model.Patient;
import com.feo3o.patient_management.repository.PatientRepository;
import com.feo3o.patient_management.service.dto.PatientResponseDTO;
import com.feo3o.patient_management.service.mapper.PatientMapper;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author feo3o
 */

@Service
public class PatientService {
    
    private PatientRepository patientRepository;
    
    public PatientService(PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }
    
    // Get all patients
    public List<PatientResponseDTO> getPatients(){
        List<Patient> patients = patientRepository.findAll();
        List<PatientResponseDTO> patientResponseDTOs = patients.stream().map(patient -> PatientMapper.toDTO(patient)).toList();
        return patientResponseDTOs;
    }
}
