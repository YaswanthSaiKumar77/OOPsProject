package com.OOPsProjects;

  import java.util.*;
import java.util.Scanner;

  class Products{
	  
	  int id;
	  String name;
	  int price;

	  
	  Products (int id, String name, int price){
		  
		 this.id = id;
		 this.name = name;
		 this.price =price;
		 
	  }
	  
	  void display() {
		  System.out.println(id + " " + name + "Rs " + price);
	  }
  }

        interface payment{
        	
        	void pay(int amount);
        		
        	}
        
        
        class UPI implements payment {
        	
        	public void pay(int amount) {
        		System.out.println("paid " + amount + "Using card");
        	}
        }

        

        class Card implements payment {
            public void pay(int amount) {
                System.out.println("Paid " + amount + " using Card");


            }
        }


public class ExampleOnlineshooping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		
		ArrayList<Products> carts = new ArrayList<>();
		
		carts.add(new Products(1, "Mobile", 10000));
		carts.add(new Products(2, "Laptop", 50000));
		
		
		
		System.out.println("Products");
		
		 for(Products p: carts) {
			  p.display();
		 }
		
		// Total calculation
	        int total = 0;
	        for (Products p : carts) {
	            total += p.price;
	        }

	        System.out.println("Total amount: " + total);

	        // Payment choice
	        System.out.println("Choose payment: 1.UPI 2.Card");
	        int choice = sc.nextInt();

	        payment payment;

	        if (choice == 1) {
	            payment = new UPI();
	        } else {
	            payment = new Card();
	        }

	        payment.pay(total);

	        sc.close();  
	}

}
