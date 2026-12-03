package service;

import domain.FoodMenu;
import domain.Rating;
import domain.Restaurant;

import java.util.List;

public interface RestaurantRepository {

    public void saveRestaurant(Restaurant restaurant);
    public void addNewMenu(FoodMenu menu, Integer restaurantId);
    public  Restaurant getRestaurantById(Integer restaurantId);
    public List<Restaurant> getAllRestaurants();

}
