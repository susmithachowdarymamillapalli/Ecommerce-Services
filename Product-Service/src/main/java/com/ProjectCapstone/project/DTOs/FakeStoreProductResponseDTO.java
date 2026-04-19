package com.ProjectCapstone.project.DTOs;

import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductResponseDTO {
    private Long id;
    private String title;
    private String category;
    private Double price;
    private String description;
    private String image;

    public Product toProduct(){
        Product product = new Product();
        product.setId(this.id);
        product.setTitle(this.title);
        product.setPrice(this.price);
        product.setDescription(this.description);
        product.setImageUrl(this.image);

        Category category = new Category();
        category.setName(this.category);
        product.setCategory(category);

        return product;
    }
}
