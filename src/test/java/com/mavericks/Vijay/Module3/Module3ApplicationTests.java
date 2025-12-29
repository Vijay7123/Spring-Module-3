package com.mavericks.Vijay.Module3;

import com.mavericks.Vijay.Module3.entities.ProductEntity;
import com.mavericks.Vijay.Module3.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class Module3ApplicationTests {

    @Autowired
    private ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

    @Test
    public void testRepository(){
        ProductEntity entity =  ProductEntity.builder()
                .sku("PX Pvt Ltd.")
                .title("Cricket bat FAF:13")
                .price(BigDecimal.valueOf(520000.23))
                .quantity(15)
                .build();

        ProductEntity savedEntity = productRepository.save(entity);
        System.out.println(savedEntity);

    }

    @Test
    public void getRepository(){
        List<ProductEntity> allProducts = productRepository.findAll();
        System.out.println(allProducts);
    }

    @Test
    public void getRepositoryByTitles(){
        List<ProductEntity> entities = productRepository.findByTitle("panner tikka burger");
        System.out.println(entities);
    }

    @Test
    public void getProductsAfterThisDate(){
        List<ProductEntity> items = productRepository.findByCreatedAtAfter(
                LocalDateTime.of(2026,5,8,4,8,12));
        System.out.println(items);
    }
    @Test
    public void method5()
    {
        List<ProductEntity> items = productRepository.findByQuantityAndPrice(10, BigDecimal.valueOf(10000.00));
        System.out.println(items);

    }

    @Test
    public void method6()
    {
        List<ProductEntity> items = productRepository.findByQuantityGreaterThanAndPriceLessThan(10,BigDecimal.valueOf(300000.00));
        items.stream()
                .forEach(item -> {
                    System.out.println(("-".repeat(10)));
                    System.out.println("ID of the Product:"+item.getId());
                    System.out.println("Title of the Product:"+item.getTitle());
                    System.out.println("Quantity of the product:"+item.getQuantity());
                    System.out.println("Price of each product:"+item.getPrice());
                    System.out.println("Sku code:"+item.getSku());
                    System.out.println("Creation time stamp:"+item.getCreatedAt());
                    System.out.println("Update time stamp"+item.getUpdatedAt());
                    System.out.println("-".repeat(10));
                });
    }

    @Test
    public void method7(){
        List<ProductEntity> items = productRepository.findByTitleLike("%pa%");
        System.out.println(items);
    }

    @Test
    public void method8(){
        List<ProductEntity> items = productRepository.findByTitleContaining("pa");
        System.out.println(items);

    }
    @Test
    public void method9(){
        List<ProductEntity> items = productRepository.findByTitleContainingIgnoreCase("PA",null);
        System.out.println(items);

    }

    @Test
    public void method10(){
       Optional<ProductEntity> item = productRepository.findBySkuAndPrice("diary_milk",BigDecimal.valueOf(100.00));
        System.out.println(item);
    }

    @Test
    public void method11(){
        Optional<ProductEntity> item = productRepository.findBySku("diary_milk");
        System.out.println(item);
    }

}
