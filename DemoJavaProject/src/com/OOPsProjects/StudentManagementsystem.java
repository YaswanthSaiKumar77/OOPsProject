package com.OOPsProjects;


import java.util.*;

//Student class (Encapsulation)
class Student {

 private int id;
 private String name;
 private int marks;

 // Constructor
 Student(int id, String name, int marks) {
     this.id = id;
     this.name = name;
     this.marks = marks;
 }

 // Getter
 public int getId() {
     return id;
 }

 // Display method
 public void display() {
     System.out.println(id + " " + name + " " + marks);
 }
}

//Main class
public class StudentManagementsystem {

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     ArrayList<Student> list = new ArrayList<>();

     int choice;

     do {
         System.out.println("\n1.Add 2.Display 3.Search 4.Delete 5.Exit");
         choice = sc.nextInt();

         switch (choice) {

             case 1:
                 System.out.print("Enter id: ");
                 int id = sc.nextInt();

                 System.out.print("Enter name: ");
                 String name = sc.next();

                 System.out.print("Enter marks: ");
                 int marks = sc.nextInt();

                 list.add(new Student(id, name, marks));
                 System.out.println("Student added");
                 break;

             case 2:
                 for (Student s : list) {
                     s.display();
                 }
                 break;

             case 3:
                 System.out.print("Enter id to search: ");
                 int sid = sc.nextInt();

                 boolean found = false;

                 for (Student s : list) {
                     if (s.getId() == sid) {
                         s.display();
                         found = true;
                     }
                 }

                 if (!found) {
                     System.out.println("Student not found");
                 }
                 break;

             case 4:
                 System.out.print("Enter id to delete: ");
                 int did = sc.nextInt();

                 list.removeIf(s -> s.getId() == did);
                 System.out.println("Student deleted (if exists)");
                 break;

             case 5:
                 System.out.println("Thank you!");
                 break;

             default:
                 System.out.println("Invalid choice");
         }

     } while (choice != 5);

     sc.close();
 }
}

















































































