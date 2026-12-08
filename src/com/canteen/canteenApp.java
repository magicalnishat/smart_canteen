
package com.canteen;

public class canteenApp {

    public static void main(String[] args) {

        // Create backend services
        FoodService foodService = new FoodService();
        CartService cartService = new CartService();
        OrderService orderService = new OrderService();

        // Display food menu
        System.out.println("WELCOME TO SMART CANTEEN");
        foodService.displayAllFood();

        // Add food to cart
        Food burger = foodService.findFoodById(101);
        Food juice = foodService.findFoodById(106);

        cartService.addToCart(burger, 2);
        cartService.addToCart(juice, 1);

        // Display cart
        cartService.displayCart();

        // Place order
        Order order = orderService.placeOrder(
            cartService, "12:30 PM"
        );

        // Display order details
        if (order != null) {
            order.displayOrder();
        }

        // Admin updates order status
        orderService.updateOrderStatus(
            1001, "Ready for Pickup"
        );

        // Display admin statistics
        System.out.println("\n===== ADMIN DASHBOARD =====");
        System.out.println(
            "Total Orders: " + orderService.getTotalOrders()
        );
        System.out.println(
            "Total Revenue: Rs. " + orderService.getTotalRevenue()
        );

        System.out.println("\nSMART CANTEEN PROGRAM COMPLETED!");
    }
}
