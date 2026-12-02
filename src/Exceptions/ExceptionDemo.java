package Exceptions;

// NullPointerException, IllegalStateException, ArithmeticException, ArrayIndexOutOfBoundsException
// above all are runtime exceptions we should not handle these exceptions, instead we need to fix the code to avoid these.
// SQLException/Net is not runtime exception, and it is not in the hand of developer.

import java.sql.SQLException;

public class ExceptionDemo {
    public void find(int x) throws SQLException {
        if(x % 5 == 0){
            throw new NullPointerException();
        } else if(x % 3 == 0){
            throw new InsufficientBalanceException("The balance is not sufficient");
        }else if(x % 2 == 0){
            // either you handle it here using try and catch
            // if you're not handling it then your function caller should aware that this will throw this type of exception
            // so, mention the throws exception in the method declaration also
            throw new SQLException();
        }

    }
}
