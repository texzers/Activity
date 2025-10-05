package com.activity.activity.Maths;

import com.activity.activity.Config.Tution;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Maths implements Tution {
    private static String name;
    private static final Logger logger = LoggerFactory.getLogger(Maths.class);
    @Override
    public String Tutions() {

        return "Maths class taken by: "+ name;
    }

    @PostConstruct
    public void getname(){
        logger.info("Post construct will work");
        name = "Arun";
    }

    @PreDestroy
    public void destroy(){
        logger.info("The values is getting empty");
        name = " ";
    }
}
