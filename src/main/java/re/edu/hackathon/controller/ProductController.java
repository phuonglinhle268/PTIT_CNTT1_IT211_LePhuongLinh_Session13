package re.edu.hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
        import re.edu.hackathon.common.ApiResponse;
import re.edu.hackathon.dto.request.CreateProductRequestDto;
import re.edu.hackathon.dto.response.ProductResponseDto;
import re.edu.hackathon.service.IProductService;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;

    @GetMapping
    public ApiResponse<Page<ProductResponseDto>> getAll(

            @RequestParam(defaultValue = "") String keyword,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String direction
    ) {

        return ApiResponse.success(
                productService.getAll(
                        keyword,
                        page,
                        size,
                        sortBy,
                        direction
                )
        );
    }

    @PostMapping
    public ApiResponse<ProductResponseDto> create(
            @Valid @RequestBody CreateProductRequestDto request
    ) {

        return ApiResponse.created(
                productService.create(request)
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponseDto> updatePut(

            @PathVariable Long id,

            @RequestBody CreateProductRequestDto request
    ) {

        return ApiResponse.success(
                productService.updatePut(id, request)
        );
    }



    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(
            @PathVariable Long id
    ) {

        productService.softDelete(id);

        return ApiResponse.success("Xóa thành công");
    }
}