
package com.canteen;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private List<CartItem> items;
    private double totalAmount;
    private String pickupTime;
    private String status;
    private LocalDateTime orderDate;

    public Order(int orderId, List<CartItem> cartItems, String pickupTime) {

        this.orderId = orderId;
        this.items = new ArrayList<>();

        for (CartItem item : cartItems) {
            this.items.add(new CartItem(item.getFood(), item.getQuantity()));
        }

        this.pickupTime = pickupTime;
        this.status = "Pending";
        this.orderDate = LocalDateTime.now();

        calculateTotal();
    }

    private void calculateTotal() {

        totalAmount = 0;

        for (CartItem item : items) {
            totalAmount += item.getSubtotal();
        }
    }

    public int getOrderId() {
        return orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPickupTime() {
        return pickupTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayOrder() {

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        System.out.println("\n===== ORDER DETAILS =====");
        System.out.println("Order ID: " + orderId);

        System.out.println("Order Date: " +
            orderDate.format(formatter));

        System.out.println("Items:");

        for (CartItem item : items) {
            item.displayItem();
        }

        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Pickup Time: " + pickupTime);
        System.out.println("Order Status: " + status);

        System.out.println("=========================");
    }
}
