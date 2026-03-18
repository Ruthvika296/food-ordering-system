package com.foodorder.controller;

import com.foodorder.model.FoodItem;
import com.foodorder.repo.FoodRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/mealplanner")
public class MealPlannerController {

    private final FoodRepository foodRepository;

    public MealPlannerController(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @PostMapping
    public List<FoodItem> getMealPlan(@RequestParam double budget) {
        List<FoodItem> foods = foodRepository.findAll();
        List<FoodItem> result = new ArrayList<>();

        double total = 0;

        for (FoodItem food : foods) {
            if (total + food.getPrice() <= budget) {
                result.add(food);
                total += food.getPrice();
            }
        }

        return result;
    }
}