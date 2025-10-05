package com.activity.activity.Config;

import com.activity.activity.Maths.Maths;
import com.activity.activity.Science.Science;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ConfigClass {

    @Bean
    @Qualifier("MathsClass")
    public Tution Math(){

        return new Maths();
    }

    @Bean
//    @Primary
    @Qualifier("ScienceClass")
    public Tution Science(){

        return new Science();
    }

}
