package service;

import exception.EmptyOrderException;
import exception.InsufficientBalanceException;
import exception.InvalidProductException;
import exception.InvalidQuantityException;
import exception.OutOfStockException;

public interface ShoppingService {

    void displayProducts();

    void addToCart(int productId, int quantity)
            throws InvalidProductException,
                   InvalidQuantityException,
                   OutOfStockException;

    void displayCart();

    void placeOrder()
            throws EmptyOrderException,
                   InsufficientBalanceException;
}