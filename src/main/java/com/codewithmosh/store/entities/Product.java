package com.codewithmosh.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private BigDecimal price;

    @ManyToOne(cascade = CascadeType.PERSIST)
    /**
     * Category Field in the Product Entity.
     * Product is the Owner of the Relationship
     * */
    @JoinColumn(name = "category_id")
    private Category category;

    public void addCategory(Category categ) {
        this.category = categ;//set the Owning side
        categ.getProducts().add(this);
    }
}
