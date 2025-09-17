package interview_practice.controller;

import interview_practice.dto.OrderRequest;
import interview_practice.model.Order;
import interview_practice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody OrderRequest orderRequest) {
        Order savedOrder = service.placeOrder(orderRequest);
        URI location = URI.create("/orders/" + savedOrder.getId());
        return ResponseEntity.created(location).body(savedOrder);
    }
}
