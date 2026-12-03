package controller;

import domain.OrderItems;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.OrderService;

@RestController
@RequestMapping("/v1")
public class OrderController {

    OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public ResponseEntity<?> createOrder(@RequestBody OrderItems order) {
        Integer orderId = orderService.createOrder(order);
        return ResponseEntity.ok("Order created successfully");
    }

    @PutMapping("/orders/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable Integer orderId) {
        orderService.updateOrderStatus(orderId);
        return ResponseEntity.ok("Order updated successfully");
    }


}