package com.ProjectCapstone.project.Repositories;

import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    /*
    save is used for both insert and update
    if Id present already then it will update
    else it will create a new entry
     */
    Product save(Product product);
    List<Product> findAll();
    Optional<Product> findById(long id);

    List<Product> findByCategory(Category category);

    List<Product> findByCategory_nameEquals(String categoryName);
}

