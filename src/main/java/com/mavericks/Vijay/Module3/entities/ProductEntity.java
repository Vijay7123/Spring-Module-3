package com.mavericks.Vijay.Module3.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Entity
@Table( name = "products_table",
        uniqueConstraints = {
            @UniqueConstraint(
                    name="sku_unique", // this is optional and the name is custom we can give what ever the name we want to give
                    columnNames = {"sku"} //  the column name it should be correct, and it should be available in the database table schema....
            ),
            @UniqueConstraint(
                    name="title_price_unique",
                    columnNames = {"title_v","price"}
            )
        },
        indexes = {
           @Index(name="sku_index",columnList = "sku")
        }
)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 30)
    private String sku;
    @Column(name="title_v")
    private String title;

    private BigDecimal price;

    private Integer quantity;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
