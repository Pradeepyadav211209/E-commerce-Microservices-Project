package com.product_service.dto;

import com.product_service.entity.Category;
import com.product_service.entity.Product;
import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

public class SubCategoryDto {
    private long id;
    private String name;

    private Category category;  // instead of full Category

    private Set<Product> product; // instead of full Product

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Set<Product> getProduct() {
        return product;
    }

    public void setProduct(Set<Product> product) {
        this.product = product;
    }
}
