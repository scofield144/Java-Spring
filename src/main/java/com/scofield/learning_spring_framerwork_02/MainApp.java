package com.scofield.learning_spring_framerwork_02;
import com.scofield.learning_spring_framerwork_02.looseCoupling.AppConfig;
import com.scofield.learning_spring_framerwork_02.looseCoupling.Car;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class MainApp {
    public static void main(String[] args) {
//line

//        SpringApplication.run(LearningSpringFramerworkApplication.class, args);

        AnnotationConfigApplicationContext contextGasoline = new AnnotationConfigApplicationContext();
        contextGasoline.getEnvironment().setActiveProfiles("Gasoline");
        contextGasoline.register(AppConfig.class);
        contextGasoline.refresh();

        Car myCar = contextGasoline.getBean(Car.class);
        myCar.startRunning();
        contextGasoline.close();
//        ----------------------------------------------------

        AnnotationConfigApplicationContext contextElectric = new AnnotationConfigApplicationContext();

        contextElectric .getEnvironment().setActiveProfiles("Electric");
        contextElectric .register(AppConfig.class);
        contextElectric .refresh();

         myCar = contextElectric .getBean(Car.class);
        myCar.startRunning();
        contextElectric .close();



    }
}