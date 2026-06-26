package com.sumit.productcatalogservice.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sumit.productcatalogservice.dtos.ProductDTO;
import com.sumit.productcatalogservice.exceptions.ProductNotExistsException;
import com.sumit.productcatalogservice.models.Category;
import com.sumit.productcatalogservice.models.Product;
import com.sumit.productcatalogservice.services.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    @MockitoBean(name = "storageProductService")
    private IProductService productService;

    @Autowired
    private ProductController productController;

    @Test
    void createProduct_Api_Success() throws Exception{
//        Arrange
        Category category=new Category("Category 1","Description 1");
        Product product=new Product("Product 1","Description 1",10.0,"imageUrl1",category);

        ProductDTO productDTO=product.toProductDto();
        when(productService.creatProduct(any(Product.class))).thenReturn(product);

        String requestBody= objectMapper.writeValueAsString(productDTO);
        String expectedResponse=objectMapper.writeValueAsString(productDTO);

//        Act and Assert
        MvcResult result=mockMvc.perform(post("/products")
                .contentType("application/json")
                .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedResponse))
                .andExpect(r->assertEquals(expectedResponse,r.getResponse().getContentAsString()))
                .andReturn();
    }

    @Test
    void getAllProduct_Api_Success() throws Exception {
//        Arrange
        Category category1=new Category("category 1","description 1");
        Category category2=new Category("category 2","description 2");

        Product product1=new Product("Product 1","Description 1",10.0,"imageUrl1",category1);
        Product product2=new Product("Product 2","Description 2",20.0,"imageUrl2",category2);
        List<Product> products= Arrays.asList(product1,product2);

        when(productService.getAllProducts()).thenReturn(products);

        ProductDTO productDTO=product1.toProductDto();
        ProductDTO productDTO1=product2.toProductDto();
        List<ProductDTO> productDTOS=Arrays.asList(productDTO,productDTO1);
        String expectedResponse=objectMapper.writeValueAsString(productDTOS);
        System.out.println(expectedResponse);

//        Act and Assert
        MvcResult mvcResult =mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedResponse))
                .andExpect(result -> assertEquals(expectedResponse,result.getResponse().getContentAsString()))
                .andReturn();
    }

    @Test
    void getProductById_Api_Failure() throws Exception{
        // testing with normal API call, not via API invocation.
//        Arrange
        Long productId=-1L;
        when(productService.getProductById(productId)).thenThrow(new ProductNotExistsException("Product not found"));

//       Act and Assert
        MvcResult result=mockMvc.perform(get("/products/{id}",productId))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Something went wrong"))
                .andReturn();

    }

    @Test
    void getAllProduct_Success() throws Exception{
//        Arrange

        Category category1=new Category("category 1","description 1");
        Category category2=new Category("category 2","description 2");

        Product product1=new Product("Product 1","Description 1",10.0,"imageUrl1",category1);
        Product product2=new Product("Product 2","Description 2",20.0,"imageUrl2",category2);
        List<Product> products= Arrays.asList(product1,product2);

        when(productService.getAllProducts()).thenReturn(products);

//        Act
        List<ProductDTO> expectedProductDTOs=productController.getAllProducts();

//        Assert
        assertEquals(2, expectedProductDTOs.size());
        assertEquals("Product 1",expectedProductDTOs.get(0).getName());
        assertEquals("Product 2",expectedProductDTOs.get(1).getName());
    }


    @Test
    void getProductById_Failure() throws Exception{
        // testing with normal API call, not via API invocation.
//        Arrange
        Long productId=-1L;
        when(productService.getProductById(productId)).thenThrow(new ProductNotExistsException("Product not found"));

//          Act


//        Assert
        Exception exception=assertThrows(ProductNotExistsException.class,()->productController.getProductById(productId));
        assertEquals("Product not found",exception.getMessage());
        verify(productService, times(1)).getProductById(productId);
//        Here we are checking that the productService.getProductById(productId) is called exactly once
//        during the execution fo the test.
//        and it is called with the correct productId
//        If the method is not called or called with different productId, the test will fail.

    }

    @Test
    void getProductById_Success() throws ProductNotExistsException {
//        Arrange
        Long productId=1L;
        Category category=new Category("category 1","description 1");
        Product product=new Product("Product 1","Description 1",10.0,"imageUrl1",category);
        when(productService.getProductById(productId)).thenReturn(product);

//        Act
        ResponseEntity<ProductDTO> expectedProductDTO=productController.getProductById(productId);

//        Assert
        assertEquals("Product 1",expectedProductDTO.getBody().getName());

    }



}
