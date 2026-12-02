package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepository;


@RestController 
@RequestMapping ("/api/foods")
public class FoodItemController {
    private FoodItemRepository foodItemRepository;

    public FoodItemController(FoodItemRepository foodItemRepository){
        this.foodItemRepository = foodItemRepository;
    }

    //get all food items (Read)
    @GetMapping
    public List<FoodItems> getAllFoodItems(){
        return foodItemRepository.findAll();
    }

    //post food item (create)
    @PostMapping 
    public FoodItems createFoodItem(@RequestBody FoodItems foodItem){
        return foodItemRepository.save(foodItem);
    }

    //get food item by id (read)
    @GetMapping("/{id}") 
    public  ResponseEntity<FoodItems> getFoodItemById(@PathVariable Long id){
        return foodItemRepository.findById(id)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PutMapping("/{id}")
    public FoodItems updateFoodItem(@PathVariable Long id, @RequestBody FoodItems foodItemDetails){
        FoodItems foodItem = foodItemRepository.findById(id).orElse( null);
        if (foodItem != null) {
            foodItem.setName(foodItemDetails.getName());
            foodItem.setPrice(foodItemDetails.getPrice());
            return foodItemRepository.save(foodItem);
        }
        return null;
    }


    //delete food item by id (Delete)
    @DeleteMapping ("/{id}")
    public void deleteFoodItem(@PathVariable int id){
        foodItemRepository.deleteById((long) id);
    }
}
