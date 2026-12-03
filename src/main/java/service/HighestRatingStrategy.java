package service;

import domain.Restaurant;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HighestRatingStrategy implements RestaurantSelectionStrategy{
    @Override
    public Restaurant selectRestaurant(List<Restaurant> restaurants, Map<Integer, Integer> foodItems) {
         Optional<Restaurant> selectedRestaurant = restaurants.stream().max(
                 Comparator.comparingDouble(Restaurant::getRating));
         return selectedRestaurant.orElseThrow(() -> new RuntimeException("No restaurants available"));

    }
}
