package com.ProjectCapstone.project.Models;

/*spring is not going to manage this Product so no need to use @Component
since if we mention @Component only one product will be going to refer everytime
*/

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product extends BaseModel {
    private String title;
    private String description;
    private Double price;
    private String imageUrl;
    @ManyToOne
    private Category category;
}
