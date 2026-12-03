package service;

import domain.FoodMenu;
import domain.Restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RestaurantInMemoryDBService implements RestaurantRepository {
    private final Map<Integer, Restaurant> restaurantDB = new ConcurrentHashMap<>();
    public void saveRestaurant(Restaurant restaurant) {
        if(restaurantDB.containsKey(restaurant.getId()))
            throw new IllegalArgumentException("Restaurant with id " + restaurant.getId() + " already exists");
        restaurantDB.put(restaurant.getId(), restaurant);
    }

    public void addNewMenu(FoodMenu menu ,Integer restaurantId) {
        if(!restaurantDB.containsKey(restaurantId))
            throw new IllegalArgumentException("Restaurant with id " + restaurantId + " does not exist");
        Restaurant restaurant = restaurantDB.get(restaurantId);
        restaurant.addNewMenu(menu);
        restaurantDB.put(restaurantId, restaurant);
    }

    @Override
    public Restaurant getRestaurantById(Integer restaurantId) {
        return restaurantDB.containsKey(restaurantId) ? restaurantDB.get(restaurantId) : null;
    }

    public void addRatingToRestaurant(double rating, Integer restaurantId) {
        if(!restaurantDB.containsKey(restaurantId))
            throw new IllegalArgumentException("Restaurant with id " + restaurantId + " does not exist");
        Restaurant restaurant = restaurantDB.get(restaurantId);
        restaurant.addRating(rating);
        restaurantDB.put(restaurantId, restaurant);
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return new ArrayList<>(restaurantDB.values());
    }

}
