package interview_practice.service;

import interview_practice.dto.OrderRequest;
import interview_practice.model.Order;
import interview_practice.model.Product;
import interview_practice.model.User;
import interview_practice.repositories.OrderRepository;
import interview_practice.repositories.ProductRepository;
import interview_practice.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public Order placeOrder(OrderRequest orderRequest) {

        Optional<User> user = userRepository.findById(orderRequest.getUserId());
        Order order = new Order();
        if (user.isPresent()) {
            order.setUser(user.get());
        } else {
            System.out.printf("User %d not found", orderRequest.getUserId());
            return null;
        }
        Optional<Product> product = productRepository.findById(orderRequest.getProductId());
        if (product.isPresent()) {
            order.setProduct(product.get());
        }
        else {
            System.out.printf("Product %d not found", orderRequest.getProductId());
            return null;
        }
        order.setQuantity(orderRequest.getQuantity());
        return orderRepository.save(order);
    }
}
