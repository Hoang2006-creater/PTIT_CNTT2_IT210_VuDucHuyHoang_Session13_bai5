package com.re.session13_bai5.service;

import com.re.session13_bai5.model.Prescription;
import com.re.session13_bai5.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    public List<Prescription> findAll() {
        return prescriptionRepository.findAll();
    }

    public void save(Prescription prescription) {
        prescriptionRepository.save(prescription);
    }

    public List<Prescription> findByPatientCode(String patientCode) {
        return prescriptionRepository.findByPatientCode(patientCode);
    }
}
