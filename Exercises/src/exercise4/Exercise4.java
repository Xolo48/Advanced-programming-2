/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercise4;

import java.util.Scanner;

/**
 *
 * @author MATIN-S0WLO
 */
public class Exercise4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int balance = 10000000;
        int choice;
        int amount;

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Your balance: " + balance + " Rials");
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    amount = input.nextInt();

                    if (amount > 0) {
                        balance = balance + amount;
                        System.out.println("Deposit successful!");
                        System.out.println("New balance: " + balance + " Rials");
                    } else {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    amount = input.nextInt();

                    if (amount <= 0) {
                        System.out.println("Invalid amount!");
                    } else if (amount % 50000 != 0) {
                        System.out.println("Amount must be a multiple of 50000 Rials!");
                    } else if (amount > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        balance = balance - amount;
                        System.out.println("Withdrawal successful!");
                        System.out.println("New balance: " + balance + " Rials");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}