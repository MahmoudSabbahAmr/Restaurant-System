package com.spring.restaurentt.Model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.spring.restaurentt.Model.DTO.ProductDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.engine.jdbc.Size;

import java.io.Serializable;
import java.util.List;

@Builder
@Data
@Entity
@Table(name = "product")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer productId;
    @Column(name = "name")
    private String productName;
    @Column(name = "image_Path" ,length = 100)
    private String imagePath;
    @Column(name = "description", length = 100)
    private String description;
    @Column(name = "price")
    private double price;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToMany(mappedBy = "products", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Order> orders;

    public static   Product toEntity(ProductDto dto) {
       return Product.builder()
                .productId(dto.getProductId())
                .productName(dto.getProductName())
               .imagePath(dto.getImagePath())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .build();
    }
}
