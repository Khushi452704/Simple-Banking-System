//Custom Exception Class
public class InvalidBalanceException extends Exception{
    InvalidBalanceException(String message){
        super(message);
    }
}