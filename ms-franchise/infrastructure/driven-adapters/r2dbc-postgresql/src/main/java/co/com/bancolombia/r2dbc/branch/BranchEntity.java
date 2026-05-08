package co.com.bancolombia.r2dbc.branch;


import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "branch")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchEntity {

    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "franchise_id")
    private Long franchiseId;
    private String name;

}
