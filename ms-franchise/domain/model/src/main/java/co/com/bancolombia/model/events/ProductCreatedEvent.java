package co.com.bancolombia.model.events;

import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class ProductCreatedEvent {

    private UUID eventId;
    private Long productId;
    private Long branchId;
    private Long franchiseId;
    private String productName;
    private String branchName;
    private Integer stock;
    private Instant createdAt;

}
