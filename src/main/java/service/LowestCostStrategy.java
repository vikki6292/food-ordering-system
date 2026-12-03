package service;

import domain.Restaurant;

import java.util.List;
import java.util.Map;


public class LowestCostStrategy implements RestaurantSelectionStrategy {

    @Override
    public Restaurant selectRestaurant(List<Restaurant> restaurants, Map<Integer, Integer> foodItems) {
        return restaurants.stream().min(
                (r1, r2) -> {
                    double cost1 = r1.calculateTotalCost(foodItems);
                    double cost2 = r2.calculateTotalCost(foodItems);
                    return Double.compare(cost1, cost2);
                }
        ).orElseThrow(() -> new RuntimeException("No restaurants available"));
    }
}
