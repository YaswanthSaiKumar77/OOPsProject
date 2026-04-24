package com.OOPsProjects;


import java.util.*;

//Abstract class (Abstraction)
abstract class BankAccounts {

 protected String name;
 protected int balance;

 BankAccounts(String name, int balance) {
     this.name = name;
     this.balance = balance;
 }

 abstract void withdraw(int amount);

 void deposit(int amount) {
     balance += amount;
     System.out.println("Deposit successful");
 }

 void checkBalance() {
     System.out.println("Balance: " + balance);
 }
}

//Savings Account
class SavingsAccount extends BankAccounts {

 SavingsAccount(String name, int balance) {
     super(name, balance);
 }

 void withdraw(int amount) {
     if (amount <= balance) {
         balance -= amount;
         System.out.println("Withdraw from Savings");
     } else {
         System.out.println("Insufficient balance");
     }
 }
}

//Current Account
class CurrentAccount extends BankAccounts {

 CurrentAccount(String name, int balance) {
     super(name, balance);
 }

 void withdraw(int amount) {
     balance -= amount;
     System.out.println("Withdraw from Current (overdraft allowed)");
 }
}

//Main class
public class Bankingsystem {

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     System.out.println("Enter name:");
     String name = sc.next();

     System.out.println("Enter initial balance:");
     int balance = sc.nextInt();

     System.out.println("Choose account: 1.Savings 2.Current");
     int type = sc.nextInt();

     BankAccounts acc;

     if (type == 1) {
         acc = new SavingsAccount(name, balance);
     } else {
         acc = new CurrentAccount(name, balance);
     }

     int choice;

     do {
         System.out.println("\n1.Deposit 2.Withdraw 3.Check Balance 4.Exit");
         choice = sc.nextInt();

         switch (choice) {

             case 1:
                 System.out.print("Enter amount: ");
                 acc.deposit(sc.nextInt());
                 break;

             case 2:
                 System.out.print("Enter amount: ");
                 acc.withdraw(sc.nextInt());
                 break;

             case 3:
                 acc.checkBalance();
                 break;

             case 4:
                 System.out.println("Thank you!");
                 break;

             default:
                 System.out.println("Invalid choice");
         }

     } while (choice != 4);

     sc.close();
 }
}

















































