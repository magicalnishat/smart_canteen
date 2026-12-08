
package com.canteen;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private List<Order> orderList = new ArrayList<>();

    private int nextOrderId = 1001;

    public Order placeOrder(CartService cart, String pickupTime) {

        if (cart.isEmpty()) {
            System.out.println("Cannot place order. Cart is empty!");
            return null;
        }

        if (pickupTime == null || pickupTime.trim().isEmpty()) {
            System.out.println("Please select a pickup time!");
            return null;
        }

        List<CartItem> items = new ArrayList<>();

        // Copy cart items into the order
        // The order constructor creates its own item copies.
        // We use the cart total through the copied items.
        Order order = new Order(nextOrderId, getCartItems(cart), pickupTime);

        orderList.add(order);

        nextOrderId++;

        cart.clearCart();

        System.out.println("Order placed successfully!");

        return order;
    }

    private List<CartItem> getCartItems(CartService cart) {
        return cart.getCartItems();
    }

    public void displayAllOrders() {

        System.out.println("\n===== ALL CANTEEN ORDERS =====");

        if (orderList.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orderList) {
            order.displayOrder();
        }
    }

    public Order findOrder(int orderId) {

        for (Order order : orderList) {

            if (order.getOrderId() == orderId) {
                return order;
            }
        }

        return null;
    }

    public void updateOrderStatus(int orderId, String newStatus) {

        Order order = findOrder(orderId);

        if (order != null) {
            order.setStatus(newStatus);
            System.out.println("Order status updated!");
        } else {
            System.out.println("Order not found!");
        }
    }

    public int getTotalOrders() {
        return orderList.size();
    }

    public double getTotalRevenue() {

        double revenue = 0;

        for (Order order : orderList) {
            revenue += order.getTotalAmount();
        }

        return revenue;
    }
}
