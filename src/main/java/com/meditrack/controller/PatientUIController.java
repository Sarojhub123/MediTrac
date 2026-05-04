package com.meditrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientUIController {

    @GetMapping("/patients")
    public String showPatients() {
        return "patients";
    }
}
