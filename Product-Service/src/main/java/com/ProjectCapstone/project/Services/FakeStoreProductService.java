package com.ProjectCapstone.project.Services;

import com.ProjectCapstone.project.DTOs.FakeStoreProductResponseDTO;
import com.ProjectCapstone.project.Exceptions.ProductNotFoundException;
import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service("fakeStoreProductService")
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate;

    @Autowired
    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getProductById(Long id) throws ProductNotFoundException {
        FakeStoreProductResponseDTO responseDTO = restTemplate.getForObject(
                "https://fakestoreapi.com/products/" + id,
                FakeStoreProductResponseDTO.class
        );

        if(responseDTO == null)
            throw new ProductNotFoundException("Product not found");

//        if(responseDTO == null)
//            return null;

        /*
        response is of type "FakeStoreProductResponseDTO"
        But we have to convert it to "product"
        */

        return responseDTO.toProduct();
    }

    @Override
    public List<Product> getAllProducts() {
        FakeStoreProductResponseDTO[] responseDTOS = restTemplate.getForObject(
                "https://fakestoreapi.com/products",
                FakeStoreProductResponseDTO[].class

        );

        List<Product> products = new ArrayList<>();
        for(FakeStoreProductResponseDTO responseDTO : responseDTOS){
            products.add(responseDTO.toProduct());
        }

        return products;
    }

    @Override
    public Product createProduct(String title, String description, Double price, String imageUrl, String categoryName) {

        FakeStoreProductResponseDTO responseDTO = new FakeStoreProductResponseDTO();
        responseDTO.setTitle(title);
        responseDTO.setDescription(description);
        responseDTO.setPrice(price);
        responseDTO.setImage(imageUrl);
        responseDTO.setCategory(categoryName);

        //This result have id as extra
        FakeStoreProductResponseDTO responseDTO1 = restTemplate.postForObject(
                "https://fakestoreapi.com/products",
                responseDTO,
                FakeStoreProductResponseDTO.class
        );

        return responseDTO1.toProduct();
    }

    @Override
    public Product partialUpdate(long id, Product product) {
        return null;
    }

    @Override
    public Product updateProduct(long id, Product product) {
        return null;
    }

    @Override
    public void deleteProduct(long id) {
        // FakeStore API does not support real deletion
    }

    @Override
    public List<Product> findByCategory(Category category) {
        return null;
    }

}
