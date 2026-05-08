package co.com.bancolombia.r2dbc.product;


import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "product")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Long branchId;
    private String name;
    private Integer stock;

}
