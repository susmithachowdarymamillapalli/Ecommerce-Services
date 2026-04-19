package com.ProjectCapstone.project.Controllers;

import com.ProjectCapstone.project.DTOs.ProductResponseDTO;
import com.ProjectCapstone.project.Exceptions.ProductNotFoundException;
import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import com.ProjectCapstone.project.Services.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {

    @MockitoBean
    @Qualifier("DBService")
    private ProductService productService;

    @Autowired
    private ProductController productController;

    @Test
    public void testGetProductById() throws ProductNotFoundException {
        Product dummyProduct = new Product();
        dummyProduct.setId(1L);
        dummyProduct.setTitle("Dummy Product");
        dummyProduct.setDescription("Dummy Product");
        dummyProduct.setPrice(100.0);
        dummyProduct.setImageUrl("Dummy Product");

        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        dummyProduct.setCategory(category);

        when(productService.getProductById(1L))
                .thenReturn(dummyProduct);

        ProductResponseDTO responseDTO = productController.getProductById(1L,"");

        System.out.println("DEBUG");

        assertEquals(1, responseDTO.getId());
        assertEquals("Dummy Product", responseDTO.getTitle());
        assertEquals("Dummy Product", responseDTO.getDescription());
        assertEquals(100.0, responseDTO.getPrice());
        assertEquals("Dummy Product", responseDTO.getImageUrl());
        assertEquals("Electronics", responseDTO.getCategory());
    }

    @Test
    public void testProductByIdProductIsNull() throws ProductNotFoundException {
        when(productService.getProductById(1L))
                .thenThrow(new ProductNotFoundException("Product not found with id: 1"));

        assertThrows(ProductNotFoundException.class, () -> productController.getProductById(1L));
    }

}