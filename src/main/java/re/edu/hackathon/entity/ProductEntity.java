package re.edu.hackathon.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String name;
    private String sku;
    private String detail;
    private Integer stockQuantity;
    private BigDecimal salePrice;
    private Boolean deleted = false;
    private LocalDateTime createdAt;
}
