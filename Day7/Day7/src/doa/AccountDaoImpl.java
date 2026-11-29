package doa;



import java.util.ArrayList;

import exception.InvalidAccountException;
import model.Account;

public class AccountDaoImpl implements AccountDao {

    ArrayList<Account> list = new ArrayList<>();

    public AccountDaoImpl() {

        list.add(new Account(101, "Harshada", 50000));
        list.add(new Account(102, "Ram", 30000));
        list.add(new Account(103, "Sham", 20000));
    }

    @Override
    public Account getAccount(int accNo)
            throws InvalidAccountException {

        for (Account a : list) {
            if (a.getAccNo() == accNo) {
                return a;
            }
        }

        throw new InvalidAccountException(
                "Account Number Not Found");
    }
}