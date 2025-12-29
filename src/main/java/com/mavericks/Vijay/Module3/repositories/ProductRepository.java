package com.mavericks.Vijay.Module3.repositories;

import com.mavericks.Vijay.Module3.entities.ProductEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {

   /* List<ProductEntity> findByOrderByPriceAsc();

    List<ProductEntity> findByOrderByQuantityAsc();

*/
    List<ProductEntity> findBy(Sort sort);

    List<ProductEntity> findByTitle(String title);

    List<ProductEntity> findByCreatedAtAfter(LocalDateTime after);

    List<ProductEntity> findByQuantityAndPrice(Integer quantity, BigDecimal price);
    
    List<ProductEntity> findByQuantityGreaterThanAndPriceLessThan(Integer quantity, BigDecimal price);

    List<ProductEntity> findByQuantityGreaterThanOrPriceLessThan(Integer quantity,BigDecimal price);

    List<ProductEntity> findByTitleLike(String title);

    List<ProductEntity> findByTitleContaining(String title);

    List<ProductEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Optional<ProductEntity> findBySkuAndPrice(String sku, BigDecimal price);

    @Query("select e from ProductEntity e where e.sku=:sku")
    Optional<ProductEntity> findBySku(String sku);



}
