package com.ProjectCapstone.project;

import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import com.ProjectCapstone.project.Repositories.CategoryRepository;
import com.ProjectCapstone.project.Repositories.ProductRepository;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class ProjectApplicationTests {

    @Autowired
    ProductRepository  productRepository;

    @Autowired
    CategoryRepository categoryRepository;

	@Test
	void contextLoads() {
	}

    @Test
    public void callWithTwoMethods(){
        Optional<Category> category = categoryRepository.findByName("Books");
        List<Product> product = productRepository.findByCategory(category.get());
        System.out.println(product);

    }

    @Test
    public void callwithSingleMethod(){
        List<Product> products = productRepository.findByCategory_nameEquals("Books");
        System.out.println(products);
    }

    @Test
    @Transactional
    public void N_1_problem(){
        List<Category> categories = categoryRepository.findAllWithProducts();
        for(Category category : categories){
            for(Product products : category.getProducts()){
                System.out.println(products);
            }
        }
    }

}
