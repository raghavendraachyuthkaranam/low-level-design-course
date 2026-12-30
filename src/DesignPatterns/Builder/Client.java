package DesignPatterns.Builder;

public class Client {
    public static void main(String[] args) {

        // approach - 1 : taking help of SoldItemBuilder for creating a SoldItem object
        // validation and conditional checks will happen in the SoldItem constructor during object creation
        SoldItemBuilder soldItemBuilder = new SoldItemBuilder();
        soldItemBuilder.setId(1);
        soldItemBuilder.setItem("Book");
        soldItemBuilder.setDiscount(5.0);
        soldItemBuilder.setQuantity(5);
        soldItemBuilder.setPrice(50);

        SoldItem soldItem = new SoldItem(soldItemBuilder);

        // approach - 2: Improving further
        // soldItemHelper object reference is repetitive, why not we set the things up similar to Streams
        // the class for which we are creating the object has the control on who will help them
        // responsibility/reliability is increasing on the SoldItemBuilder class because SoldItem class itself gave me the object
        // since getBuilder() method is static we need to call this method using its class name
        // getBuilder() method will return the new object to the SoldItemBuilder reference
        // it is clear, and it has connection between SoldItem and SoldItemBuilder
        // SoldItemBuilder has now become Builder
        SoldItemBuilder soldItemBuilder1 =
                        SoldItem
                        .getBuilder()
                        .setId(2)
                        .setItem("iPad")
                        .setDiscount(10.0)
                        .setQuantity(1)
                        .setPrice(500);
//        SoldItem soldItem1 = new SoldItem(soldItemBuilder1);
        SoldItem soldItem1 = soldItemBuilder1.build();

        // above one becomes

        // here we get a feel like everything is done by SoldItem class itself without SoldItemBuilder class

        SoldItem soldItem2 =
                SoldItem
                        .getBuilder() // -> SoldItemBuilder Object
                        .setId(2)
                        .setItem("iPad")
                        .setDiscount(10.0)
                        .setQuantity(1)
                        .setPrice(500) // ready
                        .build(); // soldItemBuilder.build

//        StringBuilder



    }
}
