package com.OOPsProjects;


import java.util.*;

//Base class (Abstraction)
abstract class Vehicle {

 String name;
 int speed;

 Vehicle(String name, int speed) {
     this.name = name;
     this.speed = speed;
 }

 abstract void start();

 void display() {
     System.out.println("Name: " + name + ", Speed: " + speed);
 }
}

//Car class (Inheritance)
class Car extends Vehicle {

 Car(String name, int speed) {
     super(name, speed);
 }

 void start() {
     System.out.println(name + " starts with key");
 }
}

//Bike class (Inheritance)
class Bike extends Vehicle {

 Bike(String name, int speed) {
     super(name, speed);
 }

 void start() {
     System.out.println(name + " starts with kick");
 }
}

//Main class
public class VehicalManagementSystem {
 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     Vehicle v;

     System.out.println("Choose Vehicle: 1.Car 2.Bike");
     int choice = sc.nextInt();

     if (choice == 1) {
         v = new Car("BMW", 120);
     } else {
         v = new Bike("Yamaha", 90);
     }

     v.start();     // Polymorphism
     v.display();

     sc.close();
 }
}

















































