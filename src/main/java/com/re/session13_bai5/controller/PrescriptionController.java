package com.re.session13_bai5.controller;

import com.re.session13_bai5.model.Prescription;
import com.re.session13_bai5.model.PrescriptionDetail;
import com.re.session13_bai5.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {
    @Autowired
    private PrescriptionService prescriptionService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("prescriptions", prescriptionService.findAll());
        return "list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "form";
    }

    @PostMapping
    public String save(@ModelAttribute Prescription prescription, BindingResult result) {
        for (PrescriptionDetail d : prescription.getDetails()) {
            if (d.getQuantity() < 0) {
                result.rejectValue("details", "negativeQuantity", "Số lượng thuốc không được âm");
            }
        }
        if (result.hasErrors()) {
            return "form";
        }
        prescriptionService.save(prescription);
        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String search(@RequestParam String patientCode, Model model) {
        model.addAttribute("prescriptions", prescriptionService.findByPatientCode(patientCode));
        return "list";
    }
}
