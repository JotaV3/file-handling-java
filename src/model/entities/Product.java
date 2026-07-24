package model.entities;

public class Product {
    private String name;
    private final double price;
    private final int quantity;

    public Product(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double totalValue(){
        return quantity * price;
    }

    @Override
    public String toString(){
        return name
                + ", "
                + totalValue();
    }
}
