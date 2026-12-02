package Exceptions;

import java.sql.SQLException;

public class Client {
    public static void main(String[] args)  {

        // task-1: handling SQLException in the main method using try and catch
        // so, no need to mention the throws exception in the method declaration
        // we can put as many catches as we want.
        // once try and catch are executed then finally block will run irrespective of there was any exception thrown or not
        // finally block: we can do some cleanup work or close the connection or redo certain thing
        // irrespective of try and catch ran or not run
        // task-2: InsufficientBalanceException: Custom exception

        try{
            doSomething();
        } catch(SQLException exception){
            System.out.println("Mitigated SQL Exception");
        } catch(Exception exception){
            System.out.println("Mitigated Exception: " + exception.getMessage());
        } finally {
            System.out.println("Printing something from finally block");
        }

        System.out.println("executing after try catch!");


        // task-3 : below example is retry mechanism to connect to database.

        int counter = 3;
        for(int i = 1; i <= counter; i++){
            try{
                connect();
                break;
            } catch(Exception exception){
                if(i == counter){
                    throw new RuntimeException("Connection failed even after " + counter + " tries");
                }
                System.out.println("Connection failed, will retry!");
            }
        }



//        // SQLException is part of Exception, if there was SQLException then
//        // it would have already caught by Exception's catch
//        // so no need to further explicitly write catch block for SQLException
//        // error message: java: exception java.sql.SQLException has already been caught
//        try{
//            doSomething();
//        } catch(Exception exception){
//            System.out.println("Mitigated Exception");
//        } catch(SQLException exception){
//            System.out.println("Mitigated SQL Exception: " + exception.getMessage());
//        }

    }

    public static void connect(){
        System.out.println("Connecting to Database");
        throw new RuntimeException();
    }

    public static void doSomething() throws SQLException{
        ExceptionDemo exceptionDemo = new ExceptionDemo();
        exceptionDemo.find(9);
        exceptionDemo.find(10);
        exceptionDemo.find(4);
    }


}
