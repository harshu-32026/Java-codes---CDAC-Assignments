package service;

import java.util.ArrayList;

import dao.ProductDao;
import dao.ProductDaoImpl;
import exception.*;
import model.CartItem;
import model.Customer;
import model.Product;

public class ShoppingServiceImpl
        implements ShoppingService {

    private ProductDao dao;

    private ArrayList<CartItem> cart =
            new ArrayList<>();

    private Customer customer;

    public ShoppingServiceImpl() {

        dao = new ProductDaoImpl();

        // Default Customer
        customer =
                new Customer(
                        1,
                        "Harshada",
                        60000);
    }

    @Override
    public void displayProducts() {

        System.out.println(
                "\n===== PRODUCTS =====");

        for (Product p :
                dao.getAllProducts()) {

            System.out.println(p);
        }
    }

    @Override
    public void addToCart(
            int productId,
            int quantity)
            throws InvalidProductException,
                   InvalidQuantityException,
                   OutOfStockException {

        if (quantity <= 0) {

            throw new InvalidQuantityException(
                    "Quantity must be greater than 0");
        }

        Product product =
                dao.getProduct(productId);

        if (product.getStock() == 0) {

            throw new OutOfStockException(
                    "Product is out of stock");
        }

        if (quantity > product.getStock()) {

            throw new OutOfStockException(
                    "Only " +
                    product.getStock() +
                    " items are available");
        }

        cart.add(
                new CartItem(
                        product,
                        quantity));

        System.out.println(
                "Product added to cart successfully");
    }

    @Override
    public void displayCart() {

        System.out.println(
                "\n===== SHOPPING CART =====");

        if (cart.isEmpty()) {

            System.out.println(
                    "Cart is empty");

            return;
        }

        double total = 0;

        for (CartItem item : cart) {

            System.out.println(item);

            total = total +
                    item.getTotalPrice();
        }

        System.out.println(
                "Total Amount : " + total);
    }

    @Override
    public void placeOrder()
            throws EmptyOrderException,
                   InsufficientBalanceException {

        if (cart.isEmpty()) {

            throw new EmptyOrderException(
                    "Cannot place empty order");
        }

        double total = 0;

        for (CartItem item : cart) {

            total += item.getTotalPrice();
        }

        if (total > customer.getBalance()) {

            throw new InsufficientBalanceException(
                    "Insufficient account balance");
        }

        // Deduct amount
        customer.setBalance(
                customer.getBalance() - total);

        // Reduce stock
        for (CartItem item : cart) {

            Product p = item.getProduct();

            p.setStock(
                    p.getStock()
                    - item.getQuantity());
        }

        System.out.println(
                "\nOrder Placed Successfully!");

        System.out.println(
                "Amount Paid : " + total);

        System.out.println(
                "Remaining Balance : "
                + customer.getBalance());

        cart.clear();
    }
}