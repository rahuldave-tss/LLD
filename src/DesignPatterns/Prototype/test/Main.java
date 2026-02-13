package DesignPatterns.Prototype.test;

import DesignPatterns.Prototype.model.Car;
import DesignPatterns.Prototype.model.CarRegistry;
import DesignPatterns.Prototype.model.Engine;
import DesignPatterns.Prototype.model.Feature;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Prototype Design Pattern -
        //Why is it needed? - To clone the existing objects instead of creating a new one
        //because if object creation needs more time and resources everytime, it's better to clone rather than creating a new one

        Engine sportEngine=new Engine("V8",500);

        List<Feature> sportFeatures= new ArrayList<>();
        sportFeatures.add(new Feature("Race Mode"));
        sportFeatures.add(new Feature("Sunroof"));
        sportFeatures.add(new Feature("Sport Suspension"));

        Car car1=new Car("Sports X",sportEngine,sportFeatures);
        System.out.println("1st Object :");
        System.out.println(car1);

        Car shallowCopy=car1.shallowClone();
        shallowCopy.features.get(0).name="Slow Mode";
        //it is changing the old object as well, so we use deep cloning
        System.out.println("Made a shallow copy of first object and changed feature of new object and showed 1st: ");
        System.out.println(car1);

        Car deepCopy=car1.clone();
        deepCopy.features.get(0).name="Ultra Race Mode";
        System.out.println("Old Copy: ");
        System.out.println(car1);
        System.out.println("New Copy: ");
        System.out.println(deepCopy);

        //shallow cloning is used when there are only primitives as data members,
        //else always use deep cloning i.e. create a new copy of object instead of just reference

        //Car registry - To store all templates and use it when needed
        CarRegistry.addTemplate("Sports",car1);

        //Get the car from registry and change as per needed
        Car customerCar=CarRegistry.getCar("Sports");
        customerCar.engine.type="V9";
        customerCar.engine.horsePower=1000;
        customerCar.features.get(1).name="Sunroof with Touchscreen Display";
        System.out.println("Taken object from Registry and customized according to requirements !!");
        System.out.println("Customer Car: ");
        System.out.println(customerCar);

    }
}
