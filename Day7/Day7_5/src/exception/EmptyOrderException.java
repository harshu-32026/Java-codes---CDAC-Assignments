package exception;

public class EmptyOrderException extends Exception {

    public EmptyOrderException(String msg) {
        super(msg);
    }
}