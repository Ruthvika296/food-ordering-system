package com.foodorder.controller;

import com.foodorder.model.FoodItem;
import com.foodorder.repo.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foods")
public class FoodController {

    @Autowired
    private FoodRepository foodRepository;

    // Get all food items
    @GetMapping
    public List<FoodItem> getAllFoods() {
        return foodRepository.findAll();
    }

    // Add new food item
    @PostMapping
    public FoodItem addFood(@RequestBody FoodItem foodItem) {
        return foodRepository.save(foodItem);
    }
}