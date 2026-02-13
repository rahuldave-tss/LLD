package DesignPatterns.Prototype.model;

import java.util.HashMap;

public class CarRegistry {
    private static HashMap<String,Car> carTemplates=new HashMap<>();

    public static void addTemplate(String s,Car c){
        carTemplates.putIfAbsent(s,c);
    }

    public static Car getCar(String key){
        return carTemplates.get(key).clone(); //deep copy
    }
}
