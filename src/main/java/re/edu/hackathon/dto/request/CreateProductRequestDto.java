package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CreateProductRequestDto {
    @NotBlank(message = "Code không được để trống")
    private String code;

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @NotBlank(message = "Chi tiết không được để trống")
    private String detail;

    @NotNull(message = "Số lượng không được null")
    @Min(value = 0, message = "Số lượng phải >= 0")
    private Integer stockQuantity;

    @NotNull(message = "Giá bán không được null")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal salePrice;
}
