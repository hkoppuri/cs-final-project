package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        Meal breakfast = new Meal("Breakfast");
        Meal lunch = new Meal("Lunch");
        Meal dinner = new Meal("Dinner");
        Meal snacks = new Meal("Snacks");

        ArrayList<Meal> meals = new ArrayList<>();

        meals.add(breakfast);
        meals.add(lunch);
        meals.add(dinner);
        meals.add(snacks);

        MealStorage storage = new MealStorage();
        ArrayList<Meal> savedMeals;
        try {
            savedMeals = storage.loadMeals();
        } catch (IOException e) {
            System.out.println("Failed to load saved meals: " + e.getMessage());
            return;
        }

        if (savedMeals.size() == 4) {
            breakfast.setFoods(savedMeals.get(0).getFoods());
            lunch.setFoods(savedMeals.get(1).getFoods());
            dinner.setFoods(savedMeals.get(2).getFoods());
            snacks.setFoods(savedMeals.get(3).getFoods());
        }

        double calorieGoal;
        try {
            calorieGoal = storage.loadGoal();
        } catch (IOException e) {
            System.out.println("Failed to load calorie goal: " + e.getMessage());
            return;
        }

        boolean running = true;


        while (running) {
            System.out.println("\n===== Nutrition Tracker =====");
            System.out.println("1. Search and log food");
            System.out.println("2. View daily nutrition totals");
            System.out.println("3. Set calories goal");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int menuChoice = scanner.nextInt();
            scanner.nextLine();

            if (menuChoice == 1) {
                System.out.print("Enter a food to search: ");
                String query = scanner.nextLine();

                FoodAPI api = new FoodAPI();
                ArrayList<Food> result;
                try {
                    result = api.searchFood(query);
                } catch (IOException e) {
                    System.out.println("Food search failed: " + e.getMessage());
                    continue;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Food search was interrupted.");
                    return;
                }

                if (result.isEmpty()) {
                    System.out.println("No foods found. Try another search.");
                    continue;
                }

                int number = 1;

                for (Food food : result) {
                    System.out.println(number + ". " + food.getName());
                    number++;
                }
                System.out.print("Select a food: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a food number.");
                    scanner.nextLine();
                    continue;
                }
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= result.size()) {
                    Food selectedFood = result.get(choice - 1);
                    System.out.println("Selected: " + selectedFood.getName());
                    System.out.println("Calories: " + selectedFood.getCalories());
                    System.out.println("Protein: " + selectedFood.getProtein());
                    System.out.println("Carbs: " + selectedFood.getCarbs());
                    System.out.println("Fat: " + selectedFood.getFat());

                    double grams;

                    while (true) {
                        System.out.print("Enter portion size in grams: ");
                        if (!scanner.hasNextDouble()) {
                            System.out.println("Invalid input. Please enter a number.");
                            scanner.nextLine();
                            continue;
                        }
                        grams = scanner.nextDouble();
                        scanner.nextLine();
                        if (grams <= 0 || !Double.isFinite(grams)) {
                            System.out.println("Invalid portion size. Enter a positive number.");
                            continue;
                        }
                        break;
                    }

                    double multiplier = grams / 100.0;
                    double adjustedCalories = selectedFood.getCalories() * multiplier;
                    double adjustedProtein = selectedFood.getProtein() * multiplier;
                    double adjustedCarbs = selectedFood.getCarbs() * multiplier;
                    double adjustedFat = selectedFood.getFat() * multiplier;

                    Food adjustedFood = new Food(
                            selectedFood.getName(),
                            adjustedCalories,
                            adjustedProtein,
                            adjustedCarbs,
                            adjustedFat);

                    System.out.println("\n===== Adjusted Nutrition =====");
                    System.out.printf("Portion Size: %.2f g%n", grams);
                    System.out.printf("Calories: %.2f kcal%n", adjustedCalories);


                    System.out.println("Which meal would you like to add this food to?");
                    System.out.println("1. Breakfast");
                    System.out.println("2. Lunch");
                    System.out.println("3. Dinner");
                    System.out.println("4. Snacks");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a meal number.");
                        scanner.nextLine();
                        continue;
                    }
                    int mealChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (mealChoice == 1) {
                        breakfast.addFood(adjustedFood);
                        System.out.println(selectedFood.getName() + " added to Breakfast!");
                    } else if (mealChoice == 2) {
                        lunch.addFood(adjustedFood);
                        System.out.println(selectedFood.getName() + " added to Lunch!");

                    } else if (mealChoice == 3) {
                        dinner.addFood(adjustedFood);
                        System.out.println(selectedFood.getName() + " added to Dinner!");

                    } else if (mealChoice == 4) {
                        snacks.addFood(adjustedFood);
                        System.out.println(selectedFood.getName() + " added to Snacks!");

                    } else {
                        System.out.println("Invalid meal selection.");
                    }


                } else {
                    System.out.println("Invalid Selection");
                }
            } else if (menuChoice == 2) {
                double dailyCalories = breakfast.getTotalCalories() +
                        lunch.getTotalCalories()
                        + dinner.getTotalCalories()
                        + snacks.getTotalCalories();

                double dailyProtein = breakfast.getTotalProtein() +
                        lunch.getTotalProtein()
                        + dinner.getTotalProtein()
                        + snacks.getTotalProtein();

                double dailyCarbs = breakfast.getTotalCarbs() +
                        lunch.getTotalCarbs()
                        + dinner.getTotalCarbs()
                        + snacks.getTotalCarbs();

                double dailyFat = breakfast.getTotalFat() +
                        lunch.getTotalFat()
                        + dinner.getTotalFat()
                        + snacks.getTotalFat();

                double remainingCalories = calorieGoal - dailyCalories;

                System.out.println("\n===== Daily Nutrition Summary =====");
                System.out.printf("Calories: %.2f kcal%n", dailyCalories);
                System.out.printf("Protein: %.2f g%n", dailyProtein);
                System.out.printf("Calories: %.2f g%n", dailyCarbs);
                System.out.printf("Calories: %.2f g%n", dailyFat);
                System.out.printf("Calorie Goal: %.2f kcal%n", calorieGoal);
                if (remainingCalories >= 0) {
                    System.out.printf("Remaining Calories: %.2f kcal%n", remainingCalories);
                } else {
                    System.out.printf("Calories Over Goal: %.2f kcal%n", Math.abs(remainingCalories));
                }
            } else if (menuChoice == 3) {
                System.out.print("Enter your daily calories goal: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine();
                    continue;
                }
                double newGoal = scanner.nextDouble();
                scanner.nextLine();

                if (newGoal > 0 && Double.isFinite(newGoal)) {
                    calorieGoal = newGoal;
                    System.out.println("Calorie goal updated to " + calorieGoal + " kcal!");
                } else {
                    System.out.println("Invalid calorie goal.");
                }
            } else if (menuChoice == 4) {
                try {
                    storage.saveMeals(meals);
                    storage.saveGoal(calorieGoal);
                } catch (IOException e) {
                    System.out.println("Failed to save data: " + e.getMessage());
                    continue;
                }
                running = false;
                System.out.println("Thank you for using Nutrition Tracker!");
            } else {
                System.out.println("Invalid menu choice.");
            }

        }


    }


}

