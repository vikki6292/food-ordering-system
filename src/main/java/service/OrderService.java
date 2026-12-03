package service;

import domain.*;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    OrderRepository orderRepository;
    RestaurantRepository restaurantRepository;
    RestaurantSelectionStrategy restaurantSelectionStrategy;
    RestaurantSelectionStrategyFactory restaurantSelectionStrategyFactory;

    public OrderService(OrderRepository orderRepository, RestaurantRepository restaurantRepository, RestaurantSelectionStrategyFactory restaurantSelectionStrategyFactory) {
        this.orderRepository = orderRepository;
        this.restaurantRepository = restaurantRepository;
        this.restaurantSelectionStrategyFactory = restaurantSelectionStrategyFactory;
    }

    public Integer createOrder(OrderItems order) {
        List<Restaurant> eligibleRestaurants =
                restaurantRepository.getAllRestaurants().stream()
                        .filter(r -> r.canFulfillOrder(order.getFoodItems()))
                        .toList();

        if (eligibleRestaurants.isEmpty()) {
            throw new IllegalArgumentException(
                    "No restaurant can fulfil the complete order");
        }

        RestaurantSelectionStrategy strategy =
                restaurantSelectionStrategyFactory
                        .getRestaurantSelectionStrategy(
                                order.getSelectRestaurantBy());
        Restaurant restaurant =
                strategy.selectRestaurant(
                        eligibleRestaurants,
                        order.getFoodItems());

        if (restaurant == null) {
            throw new IllegalStateException(
                    "Restaurant selection failed");
        }
        List<FoodMenu> orderItems = new ArrayList<>();

        order.getFoodItems().forEach((foodItemId, quantity) -> {

            FoodMenu menuItem =
                    restaurant.getRestaurantMenu().get(foodItemId);

            orderItems.add(new FoodMenu(
                    menuItem.getId(),
                    menuItem.getMenuName(),
                    menuItem.getPrice()
            ));
        });
        restaurant.reserveOrder();

        try {
            Integer orderId = orderRepository.getNextOrderId();

            Order newOrder = new Order(
                    orderId,
                    (int) Math.random(),
                    restaurant.getId(),
                    OrderStatus.ASSIGNED.toString(),
                    orderItems
            );

            restaurantRepository.saveRestaurant(restaurant);

            return orderRepository.createOrder(newOrder);

        } catch (RuntimeException exception) {
            restaurant.releaseOrder();
            restaurantRepository.saveRestaurant(restaurant);
            throw exception;
        }
    }

    public void updateOrderStatus(Integer orderId) {
        Order order = orderRepository.markOrderComplete(orderId);
        Restaurant restaurant = restaurantRepository.getRestaurantById(order.getRestaurantId());
        restaurant.releaseOrder();
        restaurantRepository.saveRestaurant(restaurant);
    }
}
