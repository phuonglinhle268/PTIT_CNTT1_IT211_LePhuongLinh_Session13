package re.edu.hackathon.dto.response;

import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductResponseDto {

    private Long id;

    private String code;

    private String name;

    private String sku;

    private String detail;

    private Integer stockQuantity;

    private BigDecimal salePrice;
}


























