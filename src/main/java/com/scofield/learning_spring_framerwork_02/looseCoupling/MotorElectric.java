package com.scofield.learning_spring_framerwork_02.looseCoupling;

public class MotorElectric implements Motor{
    @Override
    public void run() {
        System.out.println("Electric Motor Running");
    }
}
