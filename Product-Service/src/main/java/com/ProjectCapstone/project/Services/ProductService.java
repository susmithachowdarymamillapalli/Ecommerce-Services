package com.ProjectCapstone.project.Services;

import com.ProjectCapstone.project.Exceptions.ProductNotFoundException;
import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    public Product getProductById(Long id) throws ProductNotFoundException;

    public List<Product> getAllProducts();

    public Product createProduct(String title, String description, Double price, String imageUrl, String categoryName);

    public Product partialUpdate(long id, Product product) throws ProductNotFoundException;

    public Product updateProduct(long id, Product product) throws ProductNotFoundException;

    public void deleteProduct(long id) throws ProductNotFoundException;

    public List<Product> findByCategory(Category category);
}
