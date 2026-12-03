package controller;

import domain.FoodMenu;
import domain.Rating;
import domain.Restaurant;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.RestaurantService;



@RestController
@RequestMapping("/v1")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping("/restaurants")
    public ResponseEntity<?> createRestaurant(@RequestBody @Validated Restaurant restaurant) {
        restaurantService.createRestaurant(restaurant);
        return ResponseEntity.ok("Restaurant created successfully");
    }

    @PostMapping("/restaurants/{id}")
    public ResponseEntity<?> addNewMenu(@RequestBody @Validated FoodMenu menu ,@PathVariable Integer id) {
        restaurantService.addNewMenu(menu,id);
        return ResponseEntity.ok("Menu updated successfully");
    }

    /*@PutMapping("/restaurants/{id}/menu/{menuId}")
    public ResponseEntity<?> updateQuantity(@RequestBody @Validated FoodMenu menu ,@PathVariable Integer id, @PathVariable Integer menuId) {
        restaurantService.updateMenu(menu,id,menuId);
        return ResponseEntity.ok("Menu updated successfully");
    }*/

    @PostMapping("/restaurants/{id}")
    public ResponseEntity<?> addRatingToRestaurant(@RequestParam double rating , @PathVariable Integer id) {
        restaurantService.addRatingToRestaurant(rating,id);
        return ResponseEntity.ok("Rating added successfully");
    }




}