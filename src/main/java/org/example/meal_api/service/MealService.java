package org.example.meal_api.service;

import org.example.meal_api.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class MealService {

    private static final String URL =
            "https://www.themealdb.com/api/json/v1/1/search.php?s=";

    @Autowired
    private RestTemplate restTemplate;

    public List<Meal> getMeals(String name) {
        MealResponse response =
                restTemplate.getForObject(URL + name, MealResponse.class);

        return response != null ? response.getMeals() : List.of();
    }

    // least ingredients
    public Meal getLeastIngredientMeal(String name) {
        return getMeals(name).stream()
                .min(Comparator.comparingInt(Meal::getIngredientCount))
                .orElse(null);
    }

    // filter meals
    public List<Meal> filterMeals(String name, int max) {
        return getMeals(name).stream()
                .filter(m -> m.getIngredientCount() <= max)
                .toList();
    }
}
