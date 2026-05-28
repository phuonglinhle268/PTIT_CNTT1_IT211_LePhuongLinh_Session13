package re.edu.hackathon.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.hackathon.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    boolean existsByCode(String code);

    boolean existsBySku(String sku);

    Page<ProductEntity> findByDeletedFalseAndNameContainingIgnoreCase(String keyword, Pageable pageable);
}








































