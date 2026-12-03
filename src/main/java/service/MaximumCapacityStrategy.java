package service;

import domain.Restaurant;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class MaximumCapacityStrategy implements RestaurantSelectionStrategy{

    @Override
    public Restaurant selectRestaurant(List<Restaurant> restaurants, Map<Integer, Integer> foodItems) {
        return restaurants.stream().max(
                Comparator.comparingInt(r -> r.getRemainingCapacity())
        ).orElseThrow(() -> new RuntimeException("No restaurants available"));
    }
}
