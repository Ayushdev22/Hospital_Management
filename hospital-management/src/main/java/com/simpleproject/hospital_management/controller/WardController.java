package com.simpleproject.hospital_management.controller;

import com.simpleproject.hospital_management.model.Ward;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
public class WardController {

    HashMap<Integer , Ward> wardDb = new HashMap<Integer ,Ward>();

    @PostMapping("/saveData")
    public String saveWardData(@RequestBody Ward ward){
        wardDb.put(ward.getWardNo(), ward);
        return "Ward data save successfully";
    }
    @GetMapping("/getAllData")
    public HashMap<Integer ,Ward> findAll(){
        return wardDb ;
    }

}
