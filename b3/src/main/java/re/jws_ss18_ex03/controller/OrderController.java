package re.jws_ss18_ex03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import re.jws_ss18_ex03.entity.Order;
import re.jws_ss18_ex03.dto.OrderItemRequest;
import re.jws_ss18_ex03.entity.User;
import re.jws_ss18_ex03.repository.UserRepository;
import re.jws_ss18_ex03.service.OrderService;
import re.jws_ss18_ex03.dto.OrderItemRequest;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private UserRepository userRepository;

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public Order createOrder(@RequestBody List<OrderItemRequest> items,
                             @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderService.createOrder(user.getId(), items);
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/my")
    public List<Order> getMyOrders(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderService.getMyOrders(user.getId());
    }

    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return orderService.updateStatus(id, body.get("status"));
    }
}
