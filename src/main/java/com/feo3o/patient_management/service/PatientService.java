/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.feo3o.patient_management.service;

import com.feo3o.patient_management.repository.PatientRepository;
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
}
