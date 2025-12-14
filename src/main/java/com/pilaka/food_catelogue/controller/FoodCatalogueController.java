package com.pilaka.food_catelogue.controller;

import com.pilaka.food_catelogue.dto.FoodCataloguePage;
import com.pilaka.food_catelogue.dto.FoodItemDTO;
import com.pilaka.food_catelogue.dto.Restaurant;
import com.pilaka.food_catelogue.entity.FoodItem;
//import com.pilaka.food_catelogue.mapper.FoodItemMapper;
import com.pilaka.food_catelogue.mapper.FoodItemMapper;
import com.pilaka.food_catelogue.service.FoodCatalogueService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("food-catelogue")
@CrossOrigin
public class FoodCatalogueController {

    @Autowired
    FoodCatalogueService foodCatalogueService;

    private FoodItemMapper foodItemMapper;


    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemDTO> addFoodItem(@RequestBody FoodItemDTO foodItemDTO){
    System.out.println("ADDing new food item");
    foodCatalogueService.addFoodItem(foodItemDTO);
        return new ResponseEntity<>(foodItemDTO, HttpStatus.CREATED);
    }

    @PostMapping("/addFoodItemNew")
    public ResponseEntity<FoodItemDTO> addFoodItemNew(@RequestBody FoodItemDTO foodItemDTO){
        System.out.println("ADDing new food item");
        foodCatalogueService.addFoodItemNew(foodItemDTO);
        return new ResponseEntity<>(foodItemDTO, HttpStatus.CREATED);
    }



    @GetMapping("/fetchRestaurantAndFoodItemsById/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> fetchRestauDetailsWithFoodMenu(@PathVariable Integer restaurantId){
        FoodCataloguePage foodCataloguePage = foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);
       System.out.println(foodCataloguePage.getFoodItemsList());
        return new ResponseEntity<>(foodCataloguePage, HttpStatus.OK);
    }
//
//    @GetMapping("/fetchRestaurantById/{restaurantId}")
//    public ResponseEntity<Restaurant> fetchRestaurant(@PathVariable Long restaurantId){
//        Restaurant restaurantPage = foodCatalogueService.fetchRestaurantDetailsFromRestaurantMS(restaurantId);
//        return new ResponseEntity<>(restaurantPage, HttpStatus.OK);
//    }
@GetMapping("/listFoodItems")
    public List<FoodItem> foodItemList(){
    System.out.println("listing food");
        return foodCatalogueService.listFoodItems();
}

    @GetMapping("/foodItemListByRestaurantId/{id}")
    public List<FoodItem> foodItemListByRestaurantId(Integer id){
        System.out.println("listing food");
        return foodCatalogueService.fetchFoodItemList(id);
    }

}