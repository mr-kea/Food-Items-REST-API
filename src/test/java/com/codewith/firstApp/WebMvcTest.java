package com.codewith.firstApp;

import com.codewith.firstApp.controllers.FoodItemController;

/**
 * WebMvcTest
 */
public @interface WebMvcTest {

    Class<FoodItemController> value();

}
