package model;

public class Customer {

    private int customerId;
    private String name;
    private double balance;

    public Customer(int customerId,
                    String name,
                    double balance) {

        this.customerId = customerId;
        this.name = name;
        this.balance = balance;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {

        return "Customer ID : " + customerId +
               ", Name : " + name +
               ", Balance : " + balance;
    }
}