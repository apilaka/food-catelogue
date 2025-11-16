package com.pilaka.food_catelogue.dto;


import com.pilaka.food_catelogue.entity.FoodItem;
import com.pilaka.food_catelogue.service.FoodCatalogueService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodCataloguePage {

    @Autowired
    FoodCatalogueService foodCatalogueService ;



    private List<FoodItem> foodItemsList;
    private Restaurant restaurant;
}