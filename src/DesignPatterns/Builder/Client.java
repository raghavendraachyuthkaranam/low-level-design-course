package DesignPatterns.Builder;

public class Client {
    public static void main(String[] args) {

        // approach - 1 : taking help of SoldItemHelper for creating a SoldItem object
        // validation and conditional checks will happen in the SoldItem constructor during object creation
        SoldItemHelper soldItemHelper = new SoldItemHelper();
        soldItemHelper.setId(1);
        soldItemHelper.setItem("Book");
        soldItemHelper.setDiscount(5.0);
        soldItemHelper.setQuantity(5);
        soldItemHelper.setPrice(50);


        SoldItem soldItem = new SoldItem(soldItemHelper);
    }
}
