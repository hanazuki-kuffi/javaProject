package oop_java.polymorphism.example8;

import object.apo20.CaptainApo;

public class App {

    static void main(String[] args) {

        Car car = new Car();
        Bicycle bicycle = new Bicycle();
        Boat boat = new Boat();

//        car.go();
//        bicycle.go();
//        boat.go();

        Vehicle[] racers = {car, bicycle, boat};

        for(Vehicle race : racers) {
            race.go();
        }
    }
}
