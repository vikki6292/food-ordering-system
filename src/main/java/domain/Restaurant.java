package domain;

import jakarta.validation.constraints.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurant {
    private Integer id;
    @NotBlank(message = "Restaurant name cannot be blank")
    private String name;
    private double rating;
    @NotNull(message = "Food menu cannot be null")
    private final Map<Integer, FoodMenu> restaurantMenu = new HashMap<>();
    @PositiveOrZero(message = "Max order limit must be a non-negative integer")
    private AtomicInteger activeOrders;
    @PositiveOrZero(message = "Max order limit must be a non-negative integer")
    private int maxOrderLimit;

    public Restaurant(Integer id, String name, int maxOrderLimit , double rating) {

        if(id == null || id <= 0 || name == null || name.isBlank()  || maxOrderLimit < 0 || rating < 0.0 || rating > 5.0) {
            throw new IllegalArgumentException("Invalid restaurant details provided");
        }
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.maxOrderLimit = maxOrderLimit;
    }

    public Integer getId() {
        return id;
    }

    public Map<Integer,FoodMenu> getRestaurantMenu() {
        return Map.copyOf(restaurantMenu);
    }

    public AtomicInteger getActiveOrders() {
        return activeOrders;
    }

    public int getMaxOrderLimit() {
        return maxOrderLimit;
    }

    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public boolean canFulfillOrder(Map<Integer, Integer> requestedItems) {
        if (activeOrders.get() >= maxOrderLimit) return  false;
        return  requestedItems.keySet().stream().allMatch(itemId -> restaurantMenu.containsKey(itemId));
    }


    public void reserveOrder() {
        if (activeOrders.get() >= maxOrderLimit)
            throw new IllegalStateException("Cannot reserve order, restaurant has reached its maximum order limit");
        activeOrders.incrementAndGet();
    }

    public void releaseOrder() {
        if (activeOrders.get() <= 0)
            throw new IllegalStateException("Cannot release order, no active orders to release");
        activeOrders.decrementAndGet();
    }

    public void addRating(double newRating) {
        if (newRating < 0.0 || newRating > 5.0) {
            throw new IllegalArgumentException("Rating must be between 0.0 and 5.0");
        }
        this.rating = (this.rating + newRating) / 2;
    }

    public void addNewMenu(FoodMenu menu) {
        if(menu == null) {
            throw new IllegalArgumentException("Menu cannot be null");
        }
        if (restaurantMenu.containsKey(menu.getId())) {
            throw new IllegalArgumentException("Menu with id " + menu.getId() + " already exists");
        }
        restaurantMenu.put(menu.getId(), menu);
    }

    public double calculateTotalCost(Map<Integer, Integer> requestedItems) {
        return requestedItems.entrySet().stream()
                .mapToDouble(entry -> {
                    FoodMenu menuItem = restaurantMenu.get(entry.getKey());
                    if (menuItem == null) {
                        throw new IllegalArgumentException("Menu item with id " + entry.getKey() + " does not exist");
                    }
                    return menuItem.getPrice() * entry.getValue();
                })
                .sum();
    }

    public int getRemainingCapacity() {
        return maxOrderLimit - activeOrders.get();
    }

}
