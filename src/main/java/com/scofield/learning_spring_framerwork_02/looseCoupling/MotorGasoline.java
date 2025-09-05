package com.scofield.learning_spring_framerwork_02.looseCoupling;

public class MotorGasoline implements Motor {
    @Override
    public void run() {
        System.out.println("Gasoline Motor Running");
    }
}
