package dao;

import java.util.ArrayList;

import exception.InvalidProductException;
import model.Product;

public class ProductDaoImpl implements ProductDao {

    ArrayList<Product> products =
            new ArrayList<>();

    public ProductDaoImpl() {

        // Default Products

        products.add(
                new Product(
                        101,
                        "Laptop",
                        55000,
                        5));

        products.add(
                new Product(
                        102,
                        "Mobile",
                        25000,
                        10));

        products.add(
                new Product(
                        103,
                        "Headphones",
                        2000,
                        0));

        products.add(
                new Product(
                        104,
                        "Keyboard",
                        1500,
                        8));

        products.add(
                new Product(
                        105,
                        "Mouse",
                        800,
                        15));
    }

    @Override
    public Product getProduct(int productId)
            throws InvalidProductException {

        for (Product p : products) {

            if (p.getProductId() == productId) {
                return p;
            }
        }

        throw new InvalidProductException(
                "Invalid Product ID");
    }

    @Override
    public ArrayList<Product> getAllProducts() {
        return products;
    }
}