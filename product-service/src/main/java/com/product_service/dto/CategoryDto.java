package com.product_service.dto;

import com.product_service.entity.SubCategory;

import java.util.Set;

public class CategoryDto {
        private long id;
        private String name;

        private Set<SubCategoryDto> subCategories;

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

    public Set<SubCategoryDto> getSubCategories() {
        return subCategories;
    }

    public void setSubCategories(Set<SubCategoryDto> subCategories) {
        this.subCategories = subCategories;
    }
}
