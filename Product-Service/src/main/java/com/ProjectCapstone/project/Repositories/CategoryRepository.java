package com.ProjectCapstone.project.Repositories;

import com.ProjectCapstone.project.Models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
    Category save(Category category);

    @Query("SELECT DISTINCT c FROM Category c JOIN FETCH c.products")
    List<Category> findAllWithProducts();
}
