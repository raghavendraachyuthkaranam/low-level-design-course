package StreamsAndLambdas;

import java.util.*;

public class LambdaClient {
    public static void main(String[] args) {

        // task - print Hello World! from different thread not from main thread

        Runnable helloWorldPrinter = new HelloWorldPrinter();
        Thread thread = new Thread(helloWorldPrinter);
        thread.start();

        // Lambdas expressions: For Functional Interfaces which has only one abstract method. Quick use and less syntax
        // example: Runnable, Callable, Comparable, Comparator
        // Instead of creating new class
        // we can create run method directly
        Runnable newTask = () -> {
          // definition of the method
            System.out.println("Hello World!");
        };
        Thread t1 = new Thread(newTask);
        t1.start();

        // task - 2: Lambda for Comparator
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(6);
        list.add(5);
        list.add(4);
        // sort the list even element first and next odd elements
        // we won't be reusing this likewise in the class
        // lambdas are for specific single use
        Comparator<Integer> comparator = (first, second) -> {
            if(first % 2 == 0 && second % 2 != 0)
                    return -1;
            else if (first % 2 != 0  && second % 2 == 0) {
                    return 1;
            }else{
                return 0;
            }

        };

        Collections.sort(list, comparator);
        System.out.println(list);
        // or we can do in following manner

//        Collections.sort(list, (first, second) -> {
//            if(first % 2 == 0 && second % 2 != 0)
//                return -1;
//            else if (first % 2 != 0  && second % 2 == 0) {
//                return 1;
//            }else{
//                return 0;
//            }
//
//        });
//        System.out.println(list);

    }
}
