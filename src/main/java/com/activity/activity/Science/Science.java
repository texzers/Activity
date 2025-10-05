package com.activity.activity.Science;

import com.activity.activity.Config.Tution;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Science implements Tution {
      private static String name;
      private static Logger logger = LoggerFactory.getLogger(Science.class);
       @Override
       public String Tutions(){
           String s = "Science class taken by" + name;
           return s;
       }

       @PostConstruct
       public void getName(){
           logger.info("Name is assigned");
           name = "Kumar";
       }



}
