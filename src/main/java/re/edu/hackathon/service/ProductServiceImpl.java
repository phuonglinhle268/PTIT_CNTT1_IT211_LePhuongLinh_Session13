package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import re.edu.hackathon.dto.request.CreateProductRequestDto;
import re.edu.hackathon.dto.response.ProductResponseDto;
import re.edu.hackathon.entity.ProductEntity;
import re.edu.hackathon.repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final ProductRepository productRepository;

    @Override
    public Page<ProductResponseDto> getAll(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ProductEntity> productPage =
                productRepository.findByDeletedFalseAndNameContainingIgnoreCase(
                        keyword,
                        pageable
                );

        return productPage.map(this::mapToDto);
    }

    private ProductResponseDto mapToDto(ProductEntity entity) {
        return ProductResponseDto.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .name(entity.getName())
                .sku(entity.getSku())
                .detail(entity.getDetail())
                .stockQuantity(entity.getStockQuantity())
                .salePrice(entity.getSalePrice())
                .build();
    }
    @Override
    public ProductResponseDto create(CreateProductRequestDto request) {
        if (productRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Mã code đơn đã tồn tại");
        }

        if (productRepository.existsBySku(request.getSku())) {
            throw new RuntimeException("Mã sku đã tồn tại");
        }

        ProductEntity entity = ProductEntity.builder()
                .code(request.getCode())
                .name(request.getName())
                .sku(request.getSku())
                .detail(request.getDetail())
                .stockQuantity(request.getStockQuantity())
                .salePrice(request.getSalePrice())
                .deleted(false)
                .createdAt(LocalDateTime.now())
                .build();
        productRepository.save(entity);

        return mapToDto(entity);
    }



    public ProductResponseDto updatePut(Long id, CreateProductRequestDto request) {

        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

        if (request.getCode() != null) {
            entity.setCode(request.getCode());
        }

        if (request.getName() != null) {
            entity.setName(request.getName());
        }

        if (request.getSku() != null) {
            entity.setSku(request.getSku());
        }

        if (request.getDetail() != null) {
            entity.setDetail(request.getDetail());
        }

        if (request.getStockQuantity() != null) {
            entity.setStockQuantity(request.getStockQuantity());
        }

        if (request.getSalePrice() != null) {
            entity.setSalePrice(request.getSalePrice());
        }
        productRepository.save(entity);

        return mapToDto(entity);
    }

    @Override
    public void softDelete(Long id){
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));


        entity.setDeleted(true);

        productRepository.save(entity);
    }

    @Override
    public ProductResponseDto updatePatch(Long id, Map<String, Object> fields) {

        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

        fields.forEach((key, value) -> {
            switch (key) {

                case "name":
                    entity.setName((String) value);
                    break;

                case "detail":
                    entity.setDetail((String) value);
                    break;

                case "stockQuantity":
                    entity.setStockQuantity((Integer) value);
                    break;
            }
        });

        productRepository.save(entity);

        return mapToDto(entity);
    }


}






















