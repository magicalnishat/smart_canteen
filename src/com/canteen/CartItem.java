
package com.canteen;

public class CartItem {

    private Food food;
    private int quantity;

    public CartItem(Food food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public Food getFood() {
        return food;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity() {
        quantity++;
    }

    public void decreaseQuantity() {
        if (quantity > 1) {
            quantity--;
        }
    }

    public double getSubtotal() {
        return food.getPrice() * quantity;
    }

    public void displayItem() {
        System.out.println(
            food.getFoodName() +
            " x " + quantity +
            " = Rs. " + getSubtotal()
        );
    }
}
