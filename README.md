# Food and Nutrition Tracker

A Java program that helps users keep track of their daily meals, calories, and nutritional information.

## The Problem

It is challenging to keep track of how many calories and nutrients you consume throughout the day, especially if you eat out a lot. My project aims to make this easier by allowing users to search for foods, log their meals, and view their daily nutritional totals in one place.

## How It Works

The program allows users to:

- Search for foods using the USDA FoodData Central API.
- View calories, protein, carbohydrates, and fats for different foods.
- Log foods under breakfast, lunch, dinner, or snacks.
- Save and load meal information using JSON files.
- Calculate total daily calories and macronutrients.
- Set daily calorie goals and view their progress.
- Adjust nutritional values based on portion sizes in grams.
- Automatically save and restore calorie goals

The program retrieves nutritional information from the USDA API and store meal logs locally.

<img width="732" height="592" alt="diagram" src="https://github.com/user-attachments/assets/3ca5a0c8-df3a-4bac-a711-693ab6ae6d86" />



## Tech Stack

- **Language:** Java
- **API:** USDA FoodData Central API
- **Library:** Jackson for JSON processing
- **Data Storage:** Local JSON files
- **Version Control:** Git and GitHub
- **Build Tool:** Maven

## Setup

1. Install Java 25 and Maven.
2. Clone the GitHub repository.
3. Open the project in IntelliJ IDEA.
4. Obtain an API Key from USDA FoodData Central
5. Configure the USDA_API_KEY environment variable in the IntelliJ run config.
6. Allow Maven to download the required dependencies.
7. Run Main.java.

**For testing and grading, set the environment variable USDA_API_KEY to DEMO_KEY.

No personal API key or registration is required for basic testing.**

## Usage

1. Search and Log Food
2. View Daily Nutrition Totals
3. Set Calorie Goal
4. Exit

Users can search for foods, enter portion sizes in grams, and select a meal to log their food

Meal information and calorie goals are automatically saved to local JSON files when the user exits through the menu.

## Roadmap

- [x] Set up Java project and GitHub repository.
- [x] Create a Food class to store nutritional information.
- [x] Connect to the USDA FoodData Central API.
- [x] Implement a food search feature.
- [x] Allow users to log meals.
- [x] Save and load meal logs using JSON.
- [x] Calculate daily nutritional totals.
- [x] Implement calorie goals.
- [x] Implement portion size calculations.
- [x] Implement input validation and error handling.
- [x] Test the application and fix bugs.

## Future improvements

-Create a graphical user interface.
-Track meals by date.
-Display historical nutrition trends.
-Allow users to edit or remove logged foods.

## Project Documentation

The `docs/` folder contains the Eisenhower Matrix and System Diagram.

## Author

Haricharan Koppuri, https://github.com/hkoppuri/cs-final-project
