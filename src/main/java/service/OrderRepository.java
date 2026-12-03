package service;

import domain.Order;

public interface OrderRepository {

        public Integer createOrder(Order order);
        public Order markOrderComplete(Integer orderId);

        Integer getNextOrderId();
}
