package service;

import domain.Restaurant;

import java.util.List;
import java.util.Map;

public interface RestaurantSelectionStrategy {
        Restaurant selectRestaurant(List<Restaurant> restaurants , Map<Integer,Integer> foodItems);
}
