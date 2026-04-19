package com.ProjectCapstone.project.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductRequestDTO {
    private String title;
    private String category;
    private Double price;
    private String description;
    private String image;
}
