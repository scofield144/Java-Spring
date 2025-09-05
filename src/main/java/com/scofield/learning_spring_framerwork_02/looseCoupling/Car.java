package com.scofield.learning_spring_framerwork_02.looseCoupling;

public class Car {
    final private Motor motor;

    public Car(Motor motor) {
        this.motor = motor;
    }

    public void startRunning ()
    {
        motor.run();
        System.out.println("Car run.");
    }
}
