package com.activity.activity.service;

import com.activity.activity.Config.Tution;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class Services {
    @Autowired
    @Qualifier("MathsClass")
    private Tution mathsclass;

    @Autowired
    @Qualifier("ScienceClass")
    private Tution scienceclass;

    public String findMath(){
        return mathsclass.Tutions();
    }

    public String findScience(){
        return scienceclass.Tutions();
    }

}
