package re.edu.hackathon.service;

import org.springframework.data.domain.Page;
import re.edu.hackathon.dto.request.CreateProductRequestDto;
import re.edu.hackathon.dto.response.ProductResponseDto;

import java.util.Map;

public interface IProductService {
    Page<ProductResponseDto> getAll(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction
    );
    ProductResponseDto create(CreateProductRequestDto request);
    ProductResponseDto updatePut(Long id, CreateProductRequestDto request);
    ProductResponseDto updatePatch(Long id, Map<String, Object> fields);
    void softDelete(Long id);
}
