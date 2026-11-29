package serivce;

import doa.AccountDao;
import doa.AccountDaoImpl;
import exception.InsufficientBalanceException;
import exception.InvalidAccountException;
import exception.InvalidAmountException;
import model.Account;

public class AccountServiceImpl
        implements AccountService {

    AccountDao dao;

    public AccountServiceImpl() {
        dao = new AccountDaoImpl();
    }

    @Override
    public void withdraw(int accNo,
                         double amount)
            throws InvalidAccountException,
            InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than 0");
        }

        Account acc = dao.getAccount(accNo);

        if (amount > acc.getBalance()) {
            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        acc.setBalance(
                acc.getBalance() - amount);

        System.out.println(
                "Withdrawal Successful");
    }

    @Override
    public void transfer(int fromAcc,
                         int toAcc,
                         double amount)
            throws InvalidAccountException,
            InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than 0");
        }

        Account sender =
                dao.getAccount(fromAcc);

        Account receiver =
                dao.getAccount(toAcc);

        if (amount > sender.getBalance()) {
            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        sender.setBalance(
                sender.getBalance() - amount);

        receiver.setBalance(
                receiver.getBalance() + amount);

        System.out.println(
                "Transfer Successful");
    }

    @Override
    public void showAccount(int accNo)
            throws InvalidAccountException {

        System.out.println(
                dao.getAccount(accNo));
    }
}