package serivce;


import exception.*;

public interface AccountService {

    void withdraw(int accNo, double amount)
            throws InvalidAccountException,
            InvalidAmountException,
            InsufficientBalanceException;

    void transfer(int fromAcc, int toAcc,
                  double amount)
            throws InvalidAccountException,
            InvalidAmountException,
            InsufficientBalanceException;

    void showAccount(int accNo)
            throws InvalidAccountException;
}