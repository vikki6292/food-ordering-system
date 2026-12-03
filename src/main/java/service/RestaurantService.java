package service;

import domain.FoodMenu;
import domain.Rating;
import domain.Restaurant;

public class RestaurantService {
    RestaurantInMemoryDBService restaurantInMemoryDBService;
    public void createRestaurant(Restaurant restaurant) {
        restaurantInMemoryDBService.saveRestaurant(restaurant);
    }

    public void addNewMenu(FoodMenu menu, Integer restaurantId) {
        restaurantInMemoryDBService.addNewMenu(menu, restaurantId);
    }

    public void addRatingToRestaurant(double rating, Integer restaurantId) {
        restaurantInMemoryDBService.addRatingToRestaurant(rating, restaurantId);
    }
}
