package doa;



import model.Account;
import exception.InvalidAccountException;

public interface AccountDao {

    Account getAccount(int accNo)
            throws InvalidAccountException;
}
