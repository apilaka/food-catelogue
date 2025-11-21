package com.pilaka.food_catelogue.service;


import com.pilaka.food_catelogue.dto.FoodCataloguePage;
import com.pilaka.food_catelogue.dto.FoodItemDTO;
import com.pilaka.food_catelogue.dto.Restaurant;
import com.pilaka.food_catelogue.entity.FoodItem;
///import com.pilaka.food_catelogue.mapper.FoodItemMapper;
import com.pilaka.food_catelogue.mapper.FoodItemMapper;
import com.pilaka.food_catelogue.repo.FoodItemRepository;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
@Service
public class FoodCatalogueService {

    @Autowired
    FoodItemRepository foodItemRepo;

    @Autowired
    RestTemplate restTemplate;
//

FoodItemMapper foodItemMapper;

//    public ResponseEntity<FoodItemDTO> fetchUserDetailsById(Long fodItemId) {
//        Optional<FoodItem> fetchedUser = foodItemRepo.findById(fodItemId);
//
//        if (fetchedUser.isPresent()) {
//            return new ResponseEntity<>(
//                    foodItemMapper.mapFoodItemToFoodItemDTO(fetchedUser.get()),
//                    HttpStatus.OK
//            );
//        }
//
//        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
//    }

    public List<FoodItem> listFoodItems() {
        System.out.println("listing food items jlkasjdflkjsadl");
        return foodItemRepo.findAll();
    }

    public FoodCataloguePage fetchFoodCataloguePageDetails(Integer restaurantId) {
        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(Long.valueOf(restaurantId));
        return createFoodCataloguePage(foodItemList, restaurant);
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant) {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    public Restaurant fetchRestaurantDetailsFromRestaurantMS(Long restaurantId) {
        return restTemplate.getForObject(
                "http://restaurant-service/restaurant/fetchById/" + restaurantId,
                Restaurant.class
        );
    }

    private List<FoodItem> fetchFoodItemList(Integer restaurantId) {
        return foodItemRepo.findByRestaurantId(restaurantId);
    }

    public FoodItem addFoodItem(FoodItemDTO foodItemDTO){

        System.out.println("Adding new food item");
        FoodItem item = new FoodItem();
        item.setItemName(foodItemDTO.getItemName());
        item.setItemDescription(foodItemDTO.getItemDescription());
        item.setRestaurantId(foodItemDTO.getRestaurantId());
        item.setPrice(foodItemDTO.getPrice());
        item.setQuantity(foodItemDTO.getQuantity());
        item.setVeg(foodItemDTO.isVeg());
        return foodItemRepo.save(item);


    }
}
