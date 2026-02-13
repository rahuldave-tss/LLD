package DesignPatterns.Prototype.model;

public class Engine {
    public String type;
    public int horsePower;

    public Engine(String type, int horsePower) {
        this.type = type;
        this.horsePower = horsePower;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "type='" + type + '\'' +
                ", horsePower=" + horsePower +
                '}';
    }

    public Engine(Engine other){
        this.type=other.type;
        this.horsePower=other.horsePower;
//        Bolt b=new Bolt(other.b);
//        this.b=b;
    }

}
