package com.simpleproject.hospital_management.controller;


import com.simpleproject.hospital_management.model.Doctor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RequestMapping ("/doctor/api")
@RestController
public class DoctorController {

    HashMap<Integer , Doctor> doctorDb = new HashMap<>();

    //1 - {1,"ajay",Ajay123@gmail.com,cardio,male};
    //2 - {2,"vijay",vijay123@gmail.com,surgeon,male}


    @PostMapping("/save")
    public String saveDoctor(@RequestBody Doctor doctorInput){
     doctorDb.put(doctorInput.getId(),doctorInput);
     System.out.println("doctorDb is :" + doctorInput);
     return "Doctor saved successfully";
    }

    // @pathvariable - it takes the input in  the url path or endpoint
    @GetMapping("/findById/{id}")
    public Doctor findDoctorById(@PathVariable int id){
        Doctor doctor = doctorDb.get(id);
        return doctor ;
    }

    @GetMapping("/findAll")
    public Map<Integer , Doctor > findAllDoctor(){
        return doctorDb;
    }


    @DeleteMapping("/delete/{id}")
    public String deleteDoctorById(@PathVariable int id){
        doctorDb.remove(id);
        return "doctor With id :" + id + " has been deleted ";
    }

}
