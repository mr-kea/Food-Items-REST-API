package com.codewith.firstApp;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.codewith.firstApp.controllers.FoodItemController;
import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepository;

@WebMvcTest(FoodItemController.class)
class FoodItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FoodItemRepository foodItemRepository;

    @Test
    void createFoodItem_ShouldReturnCreatedFoodItem() throws Exception {
        FoodItems savedItem = new FoodItems(1L, "Pizza", 10.99);
        when(foodItemRepository.save(any(FoodItems.class))).thenReturn(savedItem);

        String requestJSON = """
                {
                    "name": "Pizza",
                    "price": 10.99
                }
                """;

        mockMvc.perform(post("/api/foods")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Pizza"))
                .andExpect(jsonPath("$.price").value(10.99));
    }

    @Test
    void getFoodItemById_ShouldReturnFoodItem() throws Exception {
        when(foodItemRepository.findById(1L))
                .thenReturn(Optional.of(new FoodItems(1L, "Burger", 5.99)));

        mockMvc.perform(get("/api/foods/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Burger"))
                .andExpect(jsonPath("$.price").value(5.99));
    }

    @Test
    void getFoodItemById_WhenNotFound_ShouldReturn404() throws Exception {
        when(foodItemRepository.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/foods/999"))
                .andExpect(status().isNotFound());
    }
}