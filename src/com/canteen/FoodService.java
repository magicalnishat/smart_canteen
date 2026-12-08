
package com.canteen;

import java.util.ArrayList;
import java.util.List;

public class FoodService {

    private List<Food> foodList = new ArrayList<>();

    public FoodService() {

        foodList.add(new Food(101, "Veg Burger", 60, true));
        foodList.add(new Food(102, "Cheese Pizza", 100, true));
        foodList.add(new Food(103, "Veg Sandwich", 50, true));
        foodList.add(new Food(104, "French Fries", 60, true));
        foodList.add(new Food(105, "Masala Dosa", 70, true));
        foodList.add(new Food(106, "Fresh Juice", 40, true));
    }

    public void displayAllFood() {

        System.out.println("===== SMART CANTEEN MENU =====");

        for (Food food : foodList) {
            food.displayFood();
        }
    }

    public Food findFoodById(int id) {

        for (Food food : foodList) {

            if (food.getFoodId() == id) {
                return food;
            }
        }

        return null;
    }

    public void updateAvailability(int id, boolean available) {

        Food food = findFoodById(id);

        if (food != null) {
            food.setAvailable(available);
            System.out.println("Food availability updated!");
        } else {
            System.out.println("Food item not found!");
        }
    }
}
