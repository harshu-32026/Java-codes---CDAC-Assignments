package test;

import java.util.Scanner;

import exception.*;
import service.ShoppingService;
import service.ShoppingServiceImpl;

public class Ecommercetest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ShoppingService service =
                new ShoppingServiceImpl();

        int choice = 0;

        do {

            System.out.println(
                    "\n===== E-COMMERCE SHOPPING SYSTEM =====");

            System.out.println("1. Display Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Display Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");

            System.out.print(
                    "Enter Choice : ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                case 1:

                    service.displayProducts();
                    break;

                case 2:

                    System.out.print(
                            "Enter Product ID : ");

                    int productId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Quantity : ");

                    int quantity =
                            sc.nextInt();

                    service.addToCart(
                            productId,
                            quantity);

                    break;

                case 3:

                    service.displayCart();
                    break;

                case 4:

                    service.placeOrder();
                    break;

                case 5:

                    System.out.println(
                            "Thank You for Shopping!");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
                }

            }
            catch (InvalidProductException e) {

                System.out.println(
                        "Error : "
                        + e.getMessage());
            }
            catch (InvalidQuantityException e) {

                System.out.println(
                        "Error : "
                        + e.getMessage());
            }
            catch (OutOfStockException e) {

                System.out.println(
                        "Error : "
                        + e.getMessage());
            }
            catch (InsufficientBalanceException e) {

                System.out.println(
                        "Error : "
                        + e.getMessage());
            }
            catch (EmptyOrderException e) {

                System.out.println(
                        "Error : "
                        + e.getMessage());
            }
            catch (java.util.InputMismatchException e) {

                System.out.println(
                        "Invalid input! Enter numbers only.");

                sc.nextLine();

                choice = 0;
            }

        } while (choice != 5);

        
    }
}