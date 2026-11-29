package dao;

import java.util.ArrayList;
import model.Product;
import exception.InvalidProductException;

public interface ProductDao {

    Product getProduct(int productId)
            throws InvalidProductException;

    ArrayList<Product> getAllProducts();
}