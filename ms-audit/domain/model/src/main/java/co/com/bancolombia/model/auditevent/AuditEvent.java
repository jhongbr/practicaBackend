package co.com.bancolombia.model.auditevent;
import lombok.*;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class AuditEvent {

    private UUID eventId;
    private Long productId;
    private Long branchId;
    private Long franchiseId;
    private String productName;
    private String branchName;
    private Integer stock;
    private Instant createdAt;
}
