package DesignPatterns.Builder;

public class SoldItem {

    // this can be huge attribute class we can add more attributes if we want
    private int id;
    private String item;
    private double price;
    private int quantity;
    // Optional parameter
    private boolean isExpress;
    private double discount;


    public SoldItem(SoldItemBuilder soldItemBuilder){
        // validations of mandatory parameters and conditions in the constructor itself
        if(soldItemBuilder.getQuantity() == 0){
            throw new IllegalArgumentException("Quantity has to be greater than 0");
        }
        id = soldItemBuilder.getId();
        isExpress = soldItemBuilder.isExpress();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isExpress() {
        return isExpress;
    }

    public void setExpress(boolean express) {
        isExpress = express;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
    public static SoldItemBuilder getBuilder(){
        return new SoldItemBuilder();
    }
}
