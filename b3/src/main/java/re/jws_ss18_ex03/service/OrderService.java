package re.jws_ss18_ex03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.jws_ss18_ex03.dto.OrderItemRequest;
import re.jws_ss18_ex03.entity.*;
import re.jws_ss18_ex03.repository.*;
import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;

    public Order createOrder(Long userId, List<OrderItemRequest> itemRequests) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = Order.builder().user(user).totalMoney(BigDecimal. ZERO).build();

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest req : itemRequests) {
            Product product = productRepository.findById(req.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            BigDecimal price = product.getPrice().multiply(BigDecimal.valueOf(req.getQuantity()));
            total = total.add(price);

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(req.getQuantity())
                    .priceBuy(product.getPrice())
                    .build();

            if (order.getItems() == null) order.setItems(new java.util.ArrayList<>());
            order.getItems().add(item);
        }
        order.setTotalMoney(total);
        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
