package com.ProjectCapstone.project.Services;

import com.ProjectCapstone.project.DTOs.FakeStoreProductResponseDTO;
import com.ProjectCapstone.project.Exceptions.ProductNotFoundException;
import com.ProjectCapstone.project.Models.Category;
import com.ProjectCapstone.project.Models.Product;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class FakeStoreProductServiceTest {

    private RestTemplate restTemplate = Mockito.mock(RestTemplate.class);

    private FakeStoreProductService fakeStoreProductService = new FakeStoreProductService(restTemplate);

    @Test
    public void testFetProductByIdAPIReturnsCorrectResponse() throws ProductNotFoundException {
        FakeStoreProductResponseDTO dummyResponse = new FakeStoreProductResponseDTO();
        dummyResponse.setId(1L);
        dummyResponse.setCategory("Electronics");
        dummyResponse.setTitle("Fake store");
        dummyResponse.setDescription("Fake store description");
        dummyResponse.setImage("Fake image");
        dummyResponse.setPrice(100.0);

        when(restTemplate.getForObject(
           "https://fakestoreapi.com/products/1",
                FakeStoreProductResponseDTO.class
        )).thenReturn(dummyResponse);

        Product product = fakeStoreProductService.getProductById(1L);

        assertEquals(1L, product.getId());
        assertNotNull(product.getCategory());
    }

    @Test
    public void TestGetProductByIdApiResponseIsNull() throws ProductNotFoundException {
        when(restTemplate.getForObject(
          "https://fakestoreapi.com/products/1",
          FakeStoreProductResponseDTO.class
        )).thenReturn(null);

        //Product product = fakeStoreProductService.getProductById(1L);

        assertThrows(
                ProductNotFoundException.class,
                () -> fakeStoreProductService.getProductById(1L)
        );
    }

    @Test
    public void testCreateProduct(){
        FakeStoreProductResponseDTO dummyResponse = new FakeStoreProductResponseDTO();
        dummyResponse.setId(1L);
        dummyResponse.setCategory("Electronics");
        dummyResponse.setTitle("dummy");
        dummyResponse.setDescription("dummy");
        dummyResponse.setImage("img/url");
        dummyResponse.setPrice(100.0);

        when(restTemplate.postForObject(
             eq("https://fakestoreapi.com/products"),
             any(),
             eq(FakeStoreProductResponseDTO.class)
        )).thenReturn(dummyResponse);

        Product product = fakeStoreProductService.createProduct(
          "dummy", "dummy", 100.0, "img/url", "Electronics"
        );

        assertEquals(1L, product.getId());
        assertNotNull(product.getCategory());
        assertEquals("Electronics", product.getCategory().getName());
        assertEquals("dummy", product.getTitle());
        assertEquals("dummy", product.getDescription());
        assertEquals(100.0, product.getPrice());
        assertEquals("img/url", product.getImageUrl());
    }

    @Test
    public void testCreateProductCheckIfApiCallIsMade(){
        FakeStoreProductResponseDTO dummyResponse = new FakeStoreProductResponseDTO();
        dummyResponse.setId(1L);
        dummyResponse.setCategory("Electronics");
        dummyResponse.setTitle("dummy");
        dummyResponse.setDescription("dummy");
        dummyResponse.setImage("img/url");
        dummyResponse.setPrice(100.0);

        when(restTemplate.postForObject(
                eq("https://fakestoreapi.com/products"),
                any(),
                eq(FakeStoreProductResponseDTO.class)
        )).thenReturn(dummyResponse);

        Product product = fakeStoreProductService.createProduct(
                "dummy", "dummy", 100.0, "img/url", "Electronics"
        );

        verify(restTemplate, times(1))
                .postForObject(
                        eq("https://fakestoreapi.com/products"),
                        any(),
                        eq(FakeStoreProductResponseDTO.class)
                );
    }

}