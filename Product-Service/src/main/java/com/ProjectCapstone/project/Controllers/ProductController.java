package com.ProjectCapstone.project.Controllers;

import com.ProjectCapstone.project.DTOs.ProductRequestDTO;
import com.ProjectCapstone.project.DTOs.ProductResponseDTO;
import com.ProjectCapstone.project.Exceptions.ProductNotFoundException;
import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import com.ProjectCapstone.project.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {
    private ProductService productService;

    @Autowired
    public ProductController(@Qualifier("DBService") ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public ProductResponseDTO getProductById(@PathVariable("id") long id) throws ProductNotFoundException {

        Product product = productService.getProductById(id);

        return ProductResponseDTO.from(product);
    }

    @GetMapping("/product")
    public List<ProductResponseDTO> getAllProducts(){
        List<Product> products = productService.getAllProducts();

        List<ProductResponseDTO> productResponseDTOS = new ArrayList<>();
        for(Product product : products){
            productResponseDTOS.add(ProductResponseDTO.from(product));
        }
        return productResponseDTOS;
    }

    @PostMapping("/product")
    public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO productRequestDTO){

        Product product = productService.createProduct(
                productRequestDTO.getTitle(),
                productRequestDTO.getDescription(),
                productRequestDTO.getPrice(),
                productRequestDTO.getImageUrl(),
                productRequestDTO.getCategoryName()
        );

        return ProductResponseDTO.from(product);
    }

    @DeleteMapping("/product/{id}")
    public void deleteProduct(@PathVariable("id") long id) throws ProductNotFoundException {
        productService.deleteProduct(id);
    }

    @PutMapping("/product/{id}")
    public ProductResponseDTO updateProduct(@PathVariable("id") long id, @RequestBody ProductRequestDTO productRequestDTO) throws ProductNotFoundException {
        Product product = new Product();
        product.setTitle(productRequestDTO.getTitle());
        product.setDescription(productRequestDTO.getDescription());
        product.setPrice(productRequestDTO.getPrice());
        product.setImageUrl(productRequestDTO.getImageUrl());

        if(productRequestDTO.getCategoryName() != null){
            Category category = new Category();
            category.setName(productRequestDTO.getCategoryName());
            product.setCategory(category);
        }

        Product updated = productService.updateProduct(id, product);
        return ProductResponseDTO.from(updated);
    }

    @PatchMapping("/product/{id}")
    public ProductResponseDTO partialUpdateProduct(@PathVariable("id") long id, @RequestBody ProductRequestDTO productRequestDTO) throws ProductNotFoundException {
        Product product = new Product();
        product.setTitle(productRequestDTO.getTitle());
        product.setDescription(productRequestDTO.getDescription());
        product.setPrice(productRequestDTO.getPrice());
        product.setImageUrl(productRequestDTO.getImageUrl());

        if(productRequestDTO.getCategoryName() != null){
            Category category = new Category();
            category.setName(productRequestDTO.getCategoryName());
            product.setCategory(category);
        }

        Product updated = productService.partialUpdate(id, product);
        return ProductResponseDTO.from(updated);
    }
}
