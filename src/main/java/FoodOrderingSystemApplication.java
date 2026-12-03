import domain.FoodMenu;
import domain.Restaurant;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import service.HighestRatingStrategy;
import service.LowestCostStrategy;
import service.MaximumCapacityStrategy;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class FoodOrderingSystemApplication {
    public static void main(String[] args) {
        System.out.println("Starting Food Ordering System Application...");
        Restaurant restaurantA =
                new Restaurant(1, "Restaurant A",  10, 4.5);

        Restaurant restaurantB =
                new Restaurant(2, "Restaurant B", 5,4.8);

        Restaurant restaurantC =
                new Restaurant(3, "Restaurant C", 20, 4.2);

        // Restaurant A
        restaurantA.addNewMenu(
                new FoodMenu(101, "Pizza", 200));
        restaurantA.addNewMenu(
                new FoodMenu(102, "Burger", 100));

        // Restaurant B
        restaurantB.addNewMenu(
                new FoodMenu(101, "Pizza", 150));
        restaurantB.addNewMenu(
                new FoodMenu(102, "Burger", 150));

        // Restaurant C
        restaurantC.addNewMenu(
                new FoodMenu(101, "Pizza", 250));
        restaurantC.addNewMenu(
                new FoodMenu(102, "Burger", 50));

        List<Restaurant> restaurants =
                List.of(restaurantA, restaurantB, restaurantC);

        // 3. Customer order: 2 pizzas and 3 burgers
        Map<Integer, Integer> requestedItems =
                Map.of(101, 2, 102, 3);

        // 4. Print total cost for each restaurant
        System.out.println("Restaurant cost comparison:");

        restaurants.forEach(restaurant ->
                System.out.println(
                        restaurant.getName() + " : Rs. "
                                + restaurant.calculateTotalCost(requestedItems)
                )
        );

        LowestCostStrategy strategy = new LowestCostStrategy();

        Restaurant selectedRestaurant =
                strategy.selectRestaurant(restaurants, requestedItems);

        System.out.println("\nSelected restaurant: "
                + selectedRestaurant.getName());
        HighestRatingStrategy ratingStrategy = new HighestRatingStrategy();
        Restaurant highestRatedRestaurant = ratingStrategy.selectRestaurant(restaurants, requestedItems);
        System.out.println("\nHighest rated restaurant: "
                + highestRatedRestaurant.getName());
    }
}