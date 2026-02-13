package DesignPatterns.Prototype.model;

public class Feature {
    public String name;

    public Feature(String name){
        this.name=name;
    }

    @Override
    public String toString() {
        return "Feature{" +
                "name='" + name + '\'' +
                '}';
    }

    public Feature(Feature other){
        this.name= other.name;
    }
}
