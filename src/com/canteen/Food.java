
package com.canteen;

public class Food {

    private int foodId;
    private String foodName;
    private double price;
    private boolean available;

    public Food(int foodId, String foodName, double price, boolean available) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.price = price;
        this.available = available;
    }

    public int getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayFood() {
        System.out.println("Food ID: " + foodId);
        System.out.println("Food Name: " + foodName);
        System.out.println("Price: Rs. " + price);
        System.out.println("Available: " + available);
        System.out.println("-------------------------");
    }
}
