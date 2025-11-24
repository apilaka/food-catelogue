package com.pilaka.food_catelogue;

import com.pilaka.food_catelogue.dto.FoodItemDTO;
import com.pilaka.food_catelogue.entity.FoodItem;
//import com.pilaka.food_catelogue.mapper.FoodItemMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@ComponentScan(basePackages = {"com.pilaka.food_catelogue"})
public class FoodCatelogueApplication {

	public static void main(String[] args) {
		SpringApplication.run(FoodCatelogueApplication.class, args);
	}
//    private FoodItemMapper foodItemMapper;
	@Bean
	@LoadBalanced
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}


}
