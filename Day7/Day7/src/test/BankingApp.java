package test;


import java.util.Scanner;

import exception.*;
import serivce.AccountService;
import serivce.AccountServiceImpl;

public class BankingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountService service =
                new AccountServiceImpl();

        int choice;

        do {

            System.out.println("\n===== ONLINE BANKING =====");

            System.out.println("1. Withdraw");
            System.out.println("2. Transfer");
            System.out.println("3. Show Account");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                case 1:

                    System.out.print(
                            "Enter Account No : ");
                    int accNo = sc.nextInt();

                    System.out.print(
                            "Enter Amount : ");
                    double amt = sc.nextDouble();

                    service.withdraw(accNo, amt);
                    break;

                case 2:

                    System.out.print(
                            "Enter Sender Account : ");
                    int from = sc.nextInt();

                    System.out.print(
                            "Enter Receiver Account : ");
                    int to = sc.nextInt();

                    System.out.print(
                            "Enter Amount : ");
                    double amount = sc.nextDouble();

                    service.transfer(
                            from, to, amount);
                    break;

                case 3:

                    System.out.print(
                            "Enter Account No : ");
                    int id = sc.nextInt();

                    service.showAccount(id);
                    break;

                case 4:

                    System.out.println(
                            "Thank You");
                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
                }

            } catch (Exception e) {

                System.out.println(
                        e.getMessage());
            }

        } while (choice != 4);

        sc.close();
    }
}