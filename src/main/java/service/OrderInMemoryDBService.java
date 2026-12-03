package service;

import domain.Order;
import domain.OrderItems;
import domain.OrderStatus;
import domain.Restaurant;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderInMemoryDBService implements OrderRepository{

    private Map<Integer, Order> orderDB = new HashMap<>();
    private static AtomicInteger orderIdCounter = new AtomicInteger(0);
    @Override
    public Integer createOrder(Order order) {
        Integer orderId = order.getOrderId();
        orderDB.put(orderId, order);
        return orderId;
    }

    @Override
    public Order markOrderComplete(Integer orderId) {
        Order order = orderDB.get(orderId);
        if(order == null) {
            throw new IllegalArgumentException("Order with id " + orderId + " does not exist");
        }
        order.setOrderStatus(OrderStatus.COMPLETED.toString());
        orderDB.put(orderId, order);
        return order;
    }

    @Override
    public Integer getNextOrderId() {
        return orderIdCounter.incrementAndGet();
    }
}
