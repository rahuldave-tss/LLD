package DesignPatterns.Prototype.model;

import java.util.ArrayList;
import java.util.List;

public class Car implements Prototype<Car>{
    public String model;
    public Engine engine;
    public List<Feature> features;

    public Car(String model, Engine engine, List<Feature> features) {
        this.model = model;
        this.engine = engine;
        this.features = features;
    }

    //shallow copy -
    //Do not create a new copy of object, other references point to same object
    public Car shallowClone(){
        return new Car(this.model,this.engine,this.features);
    }


    //deep copy -
    //Copies the content of old object to new object by creating a new object
    @Override
    public Car clone() {
        //Creates a new Engine object using copy constructor
        Engine engine1=new Engine(this.engine);

        List<Feature> features1=new ArrayList<>();
        for(Feature f:this.features){
            //adding new feature object everytime , so that if we change any feature of old object ,
            //new object features must not be changed
            features1.add(new Feature(f));
        }

        return new Car(this.model,engine1,features1);
    }

    @Override
    public String toString() {
        return """
            ------------------------------
            Car Details
            ------------------------------
            Model    : %s
            Engine   : %s
            Features : %s
            ------------------------------
            """.formatted(model, engine, features);
    }


}
