package DesignPatterns.Singleton.model;

public class Singleton {
    public String name;
    private static Singleton obj;
    private Singleton(String name){
        this.name=name;
    }
    public static Singleton getObj(String name){
        if(obj==null){
            obj=new Singleton(name);
        }
        return obj;
    }
}
