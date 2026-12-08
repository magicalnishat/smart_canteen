
package com.canteen;

import java.util.ArrayList;
import java.util.List;

public class CartService {

    private List<CartItem> cartItems = new ArrayList<>();

    public void addToCart(Food food, int quantity) {

        if (food == null) {
            System.out.println("Food item not found!");
            return;
        }

        if (!food.isAvailable()) {
            System.out.println("Sorry, this food is unavailable!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        for (CartItem item : cartItems) {

            if (item.getFood().getFoodId() == food.getFoodId()) {

                for (int i = 0; i < quantity; i++) {
                    item.increaseQuantity();
                }

                System.out.println("Cart quantity updated!");
                return;
            }
        }

        cartItems.add(new CartItem(food, quantity));

        System.out.println("Food added to cart successfully!");
    }

    public void removeFromCart(int foodId) {

        boolean removed = cartItems.removeIf(
            item -> item.getFood().getFoodId() == foodId
        );

        if (removed) {
            System.out.println("Item removed from cart!");
        } else {
            System.out.println("Item not found in cart!");
        }
    }

    public double calculateTotal() {

        double total = 0;

        for (CartItem item : cartItems) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void displayCart() {

        System.out.println("\n===== YOUR CART =====");

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        for (CartItem item : cartItems) {
            item.displayItem();
        }

        System.out.println("---------------------");
        System.out.println("Total: Rs. " + calculateTotal());
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    public void clearCart() {
        cartItems.clear();
    }
    
    public List<CartItem> getCartItems() {
    return new ArrayList<>(cartItems);
    }
}
