package org.example.meal_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Meal {

    private String strMeal;

    @JsonProperty("strIngredient1") private String i1;
    @JsonProperty("strIngredient2") private String i2;
    @JsonProperty("strIngredient3") private String i3;
    @JsonProperty("strIngredient4") private String i4;
    @JsonProperty("strIngredient5") private String i5;

    public String getStrMeal() {
        return strMeal;
    }

    // count non-empty ingredients
    public int getIngredientCount() {
        String[] arr = {i1,i2,i3,i4,i5};
        int count = 0;

        for (String s : arr) {
            if (s != null && !s.trim().isEmpty()) count++;
        }
        return count;
    }
}
