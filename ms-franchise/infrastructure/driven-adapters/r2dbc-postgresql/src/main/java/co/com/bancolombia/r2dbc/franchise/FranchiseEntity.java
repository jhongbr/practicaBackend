package co.com.bancolombia.r2dbc.franchise;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "franchise")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FranchiseEntity {

    @Id
    private Long id;
    private String name;
    
}
