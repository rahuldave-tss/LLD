package DesignPatterns.Factory.test;

import DesignPatterns.Factory.model.*;

import java.util.Scanner;

public class Main {
    static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {
        CarFactory marutiFactory=new MarutiCarFactory();
        CarFactory tataFactory=new TataCarFactory();
        CarFactory hyundaiFactory=new HyundaiCarFactory();

        while(true){
            displayMenu();
            int choice=scanner.nextInt();

            switch (choice){
                case 1:{
                    marutiFactory.getCar().drive();
                    break;
                }
                case 2:{
                    tataFactory.getCar().drive();
                    break;
                }
                case 3:{
                    hyundaiFactory.getCar().drive();
                    break;
                }
                case 4:{
                    System.out.println("Bye !!");
                    return;
                }
                default:{
                    System.out.println("Enter a valid choice !!");
                }
            }
        }

    }

    private static void displayMenu() {
        System.out.println();
        System.out.println("Which car do you need?: ");
        System.out.println("1. Maruti");
        System.out.println("2. Tata");
        System.out.println("3. Hyundai");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
}
