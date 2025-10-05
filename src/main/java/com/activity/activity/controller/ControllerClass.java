package com.activity.activity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.activity.activity.service.Services;

@RestController
@RequestMapping("/Tution")
public class ControllerClass {

    @Autowired
    private Services service;

    @RequestMapping("/MathsClass")
    public String Maths(){
       return service.findMath();
    }

    @RequestMapping("/ScienceClass")
    public String Science(){
        return service.findScience();
    }
}
