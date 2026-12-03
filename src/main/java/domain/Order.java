package domain;

import java.util.List;


public class Order {
    private Integer orderId;
    private Integer customerId;
    private  Integer restaurantId;
    private String orderStatus;
    private List<FoodMenu> orderItems;

    public Order(Integer orderId, Integer customerId, Integer restaurantId, String orderStatus, List<FoodMenu> orderItems) {
        if(orderId == null || customerId == null || restaurantId == null || orderStatus == null || orderItems == null) {
            throw new IllegalArgumentException("invalid order details provided");
        }
        this.orderId = orderId;
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.orderStatus = OrderStatus.ACCEPTED.toString();
        this.orderItems = List.copyOf(orderItems);
    }

    public Integer getOrderId() {
        return orderId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public Integer getRestaurantId() {
        return restaurantId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<FoodMenu> getOrderItems() {
        return orderItems;
    }

    void completeOrder() {
        if(!this.orderStatus.equals(OrderStatus.ASSIGNED.toString()))
            throw new IllegalStateException("Order is not assigned yet, cannot complete the order");
        this.orderStatus = OrderStatus.COMPLETED.toString();
    }




}
