package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.type.TypeReference;

public class MealStorage {

    private ObjectMapper mapper = new ObjectMapper();
    private String fileName = "meals.json";
    private String goalFileName = "goal.json";

    public void saveMeals(ArrayList<Meal> meals) throws IOException {
        File file = new File(fileName);
        mapper.writeValue(file, meals);
    }

    public ArrayList<Meal> loadMeals() throws IOException {
        File file = new File(fileName);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        return mapper.readValue(file, new TypeReference<ArrayList<Meal>>() {
        });

    }

    public void saveGoal(double calorieGoal) throws IOException {
        File file = new File(goalFileName);
        mapper.writeValue(file, calorieGoal);
    }

    public double loadGoal() throws IOException {
        File file = new File(goalFileName);

        if (!file.exists()) {
            return 2000.0;
        }
        return mapper.readValue(file, Double.class);
    }


}
