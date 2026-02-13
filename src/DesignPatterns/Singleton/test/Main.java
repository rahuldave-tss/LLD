package DesignPatterns.Singleton.test;

import DesignPatterns.Singleton.model.Singleton;

public class Main {
    public static void main(String[] args) {
        Singleton s1=Singleton.getObj("Rahul");
        Singleton s2=Singleton.getObj("Neel");

        System.out.println(s1.name);
        System.out.println(s2.name);
    }
}
