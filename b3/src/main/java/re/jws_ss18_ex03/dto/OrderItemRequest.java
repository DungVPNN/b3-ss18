package re.jws_ss18_ex03.dto;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderItemRequest {
    private Long productId;
    private int quantity;
}

