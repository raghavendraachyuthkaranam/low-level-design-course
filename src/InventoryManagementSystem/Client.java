package InventoryManagementSystem;

import java.util.*;

public class Client {
    public static void main(String[] args) {
        /*
        Tasks:
         1. Inventory management system create an Item class and then Book,Clothing and Electronics inherited from Item class
         2. Natural sorting order with price using Comparable interface
         3. Store the Item/Electronics/Book/Clothing objects in an Inventory using HashMap
         (create an inventory object just hold specifically electronics,
          specifically books and specifically clothing all under one inventory, but with segregation)
         4. Explicit comparison logic with Name or Quantity using Comparator interface
         5. Recently viewed items top 3 and dynamic way also using LinkedList or Queue or LRU cache
         6. Order processing with Order and OrderProcessing class, prioritize express order first and next is regular order.
            (use priority queue with Comparable interface)
            (use priority queue as input parameter in orderProcessing class using Comparator interface)
         */


        Item item = new Item("1","Pen",10.0,5);
        Item item1 = new Item("2","Calender",15.0, 3);

        Electronics electronics = new Electronics("3","iPad",1002,7,3);
        Book book = new Book("4","Clean Code",30,3,"ABC");
        Clothing clothing =  new Clothing("5","Shirt",2000.0,2,"L");


        List<Item> items = new ArrayList<>();
        items.add(item);
        items.add(item1);
        items.add(electronics);
        items.add(book);
        items.add(clothing);

        // here we need to define the natural sorting order for custom classes
        // wrt to id or name or price or quantity
        // we will be using Comparable Interface which ha compareTo method

        Collections.sort(items);

        for(Item i : items){
            System.out.println(i.getName() + " " + i.getPrice());
        }

        System.out.println("-----------------------------------");

        // example of sort for arraylist of integers

        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(4);
        list.add(2);
        Collections.sort(list);
        System.out.println(list);


        // Inventory
        // create an inventory object just hold specifically electronics
        // books and clothing all under one roof only but with segregation
        Inventory<Electronics> electronicsInventory = new Inventory<>();
        electronicsInventory.addItem(electronics);

        Inventory<Book> bookInventory = new Inventory<>();
        bookInventory.addItem(book);

        Inventory<Clothing> clothingInventory = new Inventory<>();
        clothingInventory.addItem(clothing);

        // we can also create a generic inventory of Item
        Inventory<Item> itemInventory = new Inventory<>();
        itemInventory.addItem(item);
        itemInventory.addItem(item1);
//        itemInventory.addItem(book);


        // Comparable : Define natural sorting order. It cannot be multiple only one
        // Comparator: Explicit comparison logic


        System.out.println("-----------------------------------");
        Collections.sort(items, new ItemQuantityComparator());
        for(Item i : items){
            System.out.println(i.getName()  + " " + i.getQuantity());
        }

        System.out.println("-----------------------------------");

        Collections.sort(items, new ItemNameComparator());
        for(Item i : items){
            System.out.println(i.getName()  + " " + i.getPrice());
        }

        // order processing
        Order order1 = new Order(1,true, 100);
        Order order2 = new Order(2,true, 300);
        Order order3 = new Order(3,false,200);
        Order order4 = new Order(4,true,800);
        Order order5 = new Order(5,false,600);
        Order order6 = new Order(6,true,150);
        // Order -> should process => 1 2 4 6 3 5
        // isExpress true should be processed first and next priority is given to regular order
        // this is natural sorting order processing and the first priority given to isExpress is true

        OrderProcessor orderProcessor = new OrderProcessor();
        orderProcessor.addOrder(order1);
        orderProcessor.addOrder(order2);
        orderProcessor.addOrder(order3);
        orderProcessor.addOrder(order4);
        orderProcessor.addOrder(order5);
        orderProcessor.addOrder(order6);

        orderProcessor.processAllOrders();


        // this is using Comparator we are passing Priority queue with OrderAmountComparator
        // explicit way of order processing
//        PriorityQueue<Order> pq = new PriorityQueue<>(new OrderAmountComparator());
//        OrderProcessor orderProcessor = new OrderProcessor(pq);
//        orderProcessor.addOrder(order1);
//        orderProcessor.addOrder(order2);
//        orderProcessor.addOrder(order3);
//        orderProcessor.addOrder(order4);
//        orderProcessor.addOrder(order5);
//        orderProcessor.addOrder(order6);
//        orderProcessor.processAllOrders();






        // Priority queue can't understand the Orders in which order it should be processed
        // it can understand the integers
        // either we can do with natural order using Comparable or use Comparator
//        PriorityQueue<Integer> priorityQueue =new PriorityQueue<>();
//        priorityQueue.add(3);
//        priorityQueue.add(2);
//        priorityQueue.add(6);
//        priorityQueue.add(1);
//
//        while(!priorityQueue.isEmpty()){
//            System.out.println(priorityQueue.poll());
//        }


        // Streams task-1:
        //  print id of each item using Streams
        items
                .stream()
                .map((x) -> {
                    return x.getId();
                })
                .forEach((x) -> {
                    System.out.println(x);
                });

        // Streams task-2:
        // print Name of each item using Streams
        items
                .stream()
                .map((x) -> {
                    return x.getName();
                })
                .forEach((x) -> {
                    System.out.println(x);
                });

        // Streams task-3:
        // Generate a list of lengths of the item names

        List<Integer> lengthOfItemNames  = items
                .stream()
                .map((x) ->{
                    return x.getName().length();
                        })
                .toList();

        System.out.println(lengthOfItemNames);

        // Streams task-4
        // generate a list of prices of items in descending order
        List<Double> pricesOfItems = items
                .stream()
                .map((x) ->{
                    return x.getPrice();
                })
                .sorted((a, b) -> {
                    if(b<a)
                        return -1;
                    else
                        return 1;
                })
                .toList();

        System.out.println(pricesOfItems);


        // Streams task-5
        // generate a list of quantity of items in ascending order
        List<Integer> quantityOfItems = items
                .stream()
                .map((x) ->{
                    return x.getQuantity();
                })
                .sorted()
                .toList();

        System.out.println(quantityOfItems);

        // Streams task-6 : Perform following in a single stream pipeline
        // Filter items with price >1000 and quantity>0
        // Extract item names
        // Remove duplicates
        // Sort names alphabetically
        // Limit to top 5 results
        // Collect into list and print

        List<String> names = items
                .stream()
                .filter((x) -> {
                    return x.getPrice() > 1000 && x.getQuantity() > 0;
                })
                .map((x) ->{
                    return x.getName();
                })
                .distinct()
                .sorted()
                .limit(5)
                .toList();

        System.out.println(names);


        // Streams task-7:
        // Reduce: aggregates the data in a single result
        // Sum of prices
        // below is the normal way
        Double total = 0.0;
        for(Item item3: items){
            total += item3.getPrice();
        }
        System.out.println("Total price of the Items: " + total);

        // using streams reduce method

        Double totalValue = items
                .stream()
                .map((x) -> x.getPrice())
                .reduce(0.0, (totalSum, price) -> {
                    return totalSum + price;
                });

        System.out.println("Using Streams reduce method - Total price of the Items: " + totalValue);


        // Streams task-8: Most expensive item: Price

        Double expensiveItem = items
                .stream()
                .map((x) -> x.getPrice())
                .reduce(Double.MIN_VALUE, (max_price, price) ->{
                    return max_price > price ? max_price : price;
                });

        System.out.println("Expensive item with Price: " + expensiveItem);


        // Streams task-9: Concatenate all the Item names together
        // can we use reduce method here?

        String str = items
                .stream()
                .map((x) -> x.getName())
                .reduce("",(ans,input)->{
                    return ans + "," + input;
                });

        System.out.println("Concatenated item names: " + str);


        // or using Optional.
        // Optional is used in such scenarios where data might be null
        // it is clear-cut signal to the person using your value that my value can be null
        // so please check isPresent  and use it

        Optional<String> strnames = items
                .stream()
                .map((x) -> x.getName())
                .reduce((ans,input)->{
                    return ans + "," + input;
                });
        if(strnames.isPresent()){
            System.out.println("Concatenated item names: " + strnames.get());
        }





    }
}
