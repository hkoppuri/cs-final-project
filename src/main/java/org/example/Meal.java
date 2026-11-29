package org.example;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Meal {

    private String name;
    private ArrayList<Food> foods;

    public Meal(String name) {
        this.name = name;
        this.foods = new ArrayList<>();
    }

    public Meal() {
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

    public void setName(String name) {
        this.name = name;
    }

    public void setFoods(ArrayList<Food> foods) {
        this.foods = foods;
    }

    @JsonIgnore
    public double getTotalCalories() {
        double total = 0.0;
        for (Food food : foods) {
            total += food.getCalories();
        }
        return total;
    }

    @JsonIgnore
    public double getTotalProtein() {
        double total = 0.0;
        for (Food food : foods) {
            total += food.getProtein();
        }
        return total;
    }

    @JsonIgnore
    public double getTotalCarbs() {
        double total = 0.0;
        for (Food food : foods) {
            total += food.getCarbs();
        }
        return total;
    }

    @JsonIgnore
    public double getTotalFat() {
        double total = 0.0;
        for (Food food : foods) {
            total += food.getFat();
        }
        return total;
    }
}
