package org.example.meal_api.controller;

import org.example.meal_api.dto.Meal;
import org.example.meal_api.service.MealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meals")
public class MealController {

    @Autowired
    private MealService mealService;

    // least ingredient meal
    @GetMapping("/least")
    public Meal least(@RequestParam String name) {
        return mealService.getLeastIngredientMeal(name);
    }

    // filter meals
    @GetMapping("/filter")
    public List<Meal> filter(
            @RequestParam String name,
            @RequestParam int maxIngredients) {

        return mealService.filterMeals(name, maxIngredients);
    }
}
