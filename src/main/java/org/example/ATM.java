package org.example;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 1000;
        int depoAmt;
        int withdrawAmt;
        System.out.println("*****\tWelcome to the ATM Machine!\t*****");
        System.out.println("*****\tPlease login to continue\t*****\n");
        int storedAccountNumber = 12345;
        int storedPIN = 6789;
        System.out.println("Enter your account number: ");
        int accNum = sc.nextInt();
        System.out.println("Enter your login PIN: ");
        int pinNum = sc.nextInt();
        if (storedAccountNumber==accNum && storedPIN==pinNum){
            System.out.println("Login successful!");
        }
        else {
            System.out.println("Invalid account number or PIN");
            System.exit(0);
        }
        int choice;
        while(true){
            System.out.println("Enter your choice: ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Your account balance is: ₹" +balance + "\n");
                    break;
                case 2:
                    System.out.println("Enter the amount for deposit: ");
                    depoAmt = sc.nextInt();
                    balance += depoAmt;
                    System.out.println("₹" + depoAmt + " deposited successfully. New balance is: " + balance + "\n");
                    break;
                case 3:
                    System.out.println("Enter the amount for withdrawal: ");
                    withdrawAmt = sc.nextInt();
                    if(withdrawAmt>balance){
                        System.out.println("Insufficient balance, Transaction Failed!\n");
                        break;
                    }
                    else{
                        balance-=withdrawAmt;
                        System.out.println("₹" + withdrawAmt + " withdrawn successfully, Remaining balance is: " + balance + "\n");
                    }
                    break;
                case 4:
                    System.out.println("Thank you, have a nice day!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}