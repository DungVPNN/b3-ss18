package re.jws_ss18_ex03.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss18_ex03.entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
