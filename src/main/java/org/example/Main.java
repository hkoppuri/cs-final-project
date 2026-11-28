package org.example;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);
        Meal breakfast = new Meal("Breakfast");
        Meal lunch = new Meal("Lunch");
        Meal dinner = new Meal("Dinner");
        Meal snacks = new Meal("Snacks");

        boolean running = true;


        while(running) {
            System.out.println("\n===== Nutrition Tracker =====");
            System.out.println("1. Search and log food");
            System.out.println("2. View daily nutrition totals");
            System.out.println("3. Exit");
            System.out.println("Enter your choice: ");

            int menuChoice = scanner.nextInt();
            scanner.nextLine();

            if (menuChoice == 1) {
                System.out.print("Enter a food to search: ");
                String query = scanner.nextLine();

                FoodAPI api = new FoodAPI();
                ArrayList<Food> result = api.searchFood(query);

                int number = 1;

                for (Food food : result) {
                    System.out.println(number + ". " + food.getName());
                    number++;
                }
                System.out.print("Select a food: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= result.size()) {
                    Food selectedFood = result.get(choice - 1);
                    System.out.println("Selected: " + selectedFood.getName());
                    System.out.println("Calories: " + selectedFood.getCalories());
                    System.out.println("Protein: " + selectedFood.getProtein());
                    System.out.println("Carbs: " + selectedFood.getCarbs());
                    System.out.println("Fat: " + selectedFood.getFat());

                    System.out.println("Which meal would you like to add this food to?");
                    System.out.println("1. Breakfast");
                    System.out.println("2. Lunch");
                    System.out.println("3. Dinner");
                    System.out.println("4. Snacks");
                    int mealChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (mealChoice == 1) {
                        breakfast.addFood(selectedFood);
                        System.out.println(selectedFood.getName() + " added to Breakfast!");
                    }
                    else if (mealChoice == 2) {
                        lunch.addFood(selectedFood);
                        System.out.println(selectedFood.getName() + " added to Lunch!");

                    }
                    else if (mealChoice == 3) {
                        dinner.addFood(selectedFood);
                        System.out.println(selectedFood.getName() + " added to Dinner!");

                    }
                    else if (mealChoice == 4) {
                        snacks.addFood(selectedFood);
                        System.out.println(selectedFood.getName() + " added to Snacks!");

                    } else {
                        System.out.println("Invalid meal selection.");
                    }


                } else {
                    System.out.println("Invalid Selection");
                }
            }

            else if (menuChoice == 2) {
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

                System.out.println("\n===== Daily Nutrition Summary =====");
                System.out.printf("Calories: %.2f kcal%n", dailyCalories);
                System.out.printf("Protein: %.2f g%n", dailyProtein);
                System.out.printf("Calories: %.2f g%n", dailyCarbs);
                System.out.printf("Calories: %.2f g%n", dailyFat);
            }

            else if (menuChoice == 3) {
                running = false;
                System.out.println("Thank you for using Nutrition Tracker!");
            }
            else {
                System.out.println("Invalid menu choice.");
            }

        }






    }


}

