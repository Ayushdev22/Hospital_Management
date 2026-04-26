package com.simpleproject.hospital_management.controller;

import com.simpleproject.hospital_management.model.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/ap1/v1/patient")
public class PatientController {

    List < Patient > patientList = new ArrayList<>();

    @PostMapping("/save")
    public String savePatient(@RequestBody Patient patient){
        patientList.add(patient);

        return "patient add successfully";
    }
    @GetMapping("/getPatient/{id}")
    public Patient getPatient (@PathVariable int id){
       Patient patient = patientList.get(id);
       return patient;
    }


    @GetMapping("/findAll")
    public List<Patient> getAll(){
        return patientList ;
    }

    @DeleteMapping("/delete/{id}")
    public String deletePaitent(@PathVariable int id){
        for(Patient p : patientList){
            if(p.getId() == id){
                patientList.remove(p);
                return "delete successfully";
            }
        }
        return "Patient id is not found";
    }

}
