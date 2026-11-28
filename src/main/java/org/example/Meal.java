package org.example;
import java.util.ArrayList;

public class Meal {

    private String name;
    private ArrayList<Food> foods;

    public Meal(String name) {
        this.name = name;
        this.foods = new ArrayList<>();
    }

    public void addFood(Food food) {
        foods.add(food);
    }

    public String getName() {
        return name;
    }

    public ArrayList<Food> getFoods() {
        return foods;
    }

    public double getTotalCalories() {
        double total = 0.0;
        for(Food food: foods) {
            total += food.getCalories();
        }
        return total;
    }

    public double getTotalProtein() {
        double total = 0.0;
        for(Food food: foods) {
            total += food.getProtein();
        }
        return total;
    }

    public double getTotalCarbs() {
        double total = 0.0;
        for(Food food: foods) {
            total += food.getCarbs();
        }
        return total;
    }

    public double getTotalFat() {
        double total = 0.0;
        for(Food food: foods) {
            total += food.getFat();
        }
        return total;
    }
}
