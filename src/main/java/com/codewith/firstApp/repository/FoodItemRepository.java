package com.codewith.firstApp.repository;
import com.codewith.firstApp.entity.FoodItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodItemRepository extends JpaRepository<FoodItems, Long> {

}
