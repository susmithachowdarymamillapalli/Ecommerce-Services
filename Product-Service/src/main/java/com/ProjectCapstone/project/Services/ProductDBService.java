package com.ProjectCapstone.project.Services;

import com.ProjectCapstone.project.Exceptions.ProductNotFoundException;
import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import com.ProjectCapstone.project.Repositories.CategoryRepository;
import com.ProjectCapstone.project.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("DBService")
//@Primary
public class ProductDBService implements ProductService{

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    @Autowired
    ProductDBService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product getProductById(Long id) throws ProductNotFoundException {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product createProduct(String title, String description, Double price, String imageUrl, String categoryName) {
        Product product = new Product();
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(imageUrl);
        product.setCategory(getCategoryFromDB(categoryName));

        return productRepository.save(product);
    }

    public Category getCategoryFromDB(String categoryName) {
        Optional<Category> categoryOptional = categoryRepository.findByName(categoryName);

        //if category empty then create a new category object and save it to DB
        if(categoryOptional.isEmpty()) {
            Category category = new Category();
            category.setName(categoryName);
            return categoryRepository.save(category);
        }

        //if category already exists in DB use same category
        return categoryOptional.get();
    }

    @Override
    public Product updateProduct(long id, Product product) throws ProductNotFoundException {
        Optional<Product> productOptional = productRepository.findById(id);

        if(productOptional.isEmpty()){
            throw new ProductNotFoundException("Product with ID " + id + " does not exist");
        }

        Product productToUpdate = productOptional.get();
        productToUpdate.setTitle(product.getTitle());
        productToUpdate.setDescription(product.getDescription());
        productToUpdate.setPrice(product.getPrice());
        productToUpdate.setImageUrl(product.getImageUrl());

        if(product.getCategory() != null){
            productToUpdate.setCategory(getCategoryFromDB(product.getCategory().getName()));
        }

        return productRepository.save(productToUpdate);
    }

    @Override
    public void deleteProduct(long id) throws ProductNotFoundException {
        if(!productRepository.existsById(id)){
            throw new ProductNotFoundException("Product with ID " + id + " does not exist");
        }
        productRepository.deleteById(id);
    }

    public Product partialUpdate(long id, Product product) throws ProductNotFoundException {
        Optional<Product> productOptional = productRepository.findById(id);

        if(productOptional.isEmpty()){
            throw new ProductNotFoundException("Product with ID " + id + " does not exist");
        }

        Product productToUpdate = productOptional.get();

        if(product.getTitle()!=null){
            productToUpdate.setTitle(product.getTitle());
        }

        if(product.getDescription()!=null){
            productToUpdate.setDescription(product.getDescription());
        }

        if(product.getPrice()!=null){
            productToUpdate.setPrice(product.getPrice());
        }

        if(product.getImageUrl()!=null){
            productToUpdate.setImageUrl(product.getImageUrl());
        }

        if(product.getCategory()!=null){
            if(getCategoryFromDB(product.getCategory().getName())!=null){
                productToUpdate.setCategory(getCategoryFromDB(product.getCategory().getName()));
            }
        }

        return productRepository.save(productToUpdate);
    }

    @Override
    public List<Product> findByCategory(Category category) {
        return null;
    }
}
