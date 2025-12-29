package com.mavericks.Vijay.Module3.controllers;

import java.util.*;

import com.mavericks.Vijay.Module3.dtos.ProductDTO;
import com.mavericks.Vijay.Module3.entities.ProductEntity;
import com.mavericks.Vijay.Module3.repositories.ProductRepository;
import com.mavericks.Vijay.Module3.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/allProducts")
    public ResponseEntity<List<ProductDTO>> getAllProducts(@RequestParam(defaultValue = "id") String sortBy){
        List<ProductDTO> products = productService.getAllProducts(sortBy);
        return ResponseEntity.ok(products);
    }

    @GetMapping("allProducts/pagination")
    public ResponseEntity<List<ProductDTO>> getAllProductsByPagination(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "0") Integer pageNo
    )
    {
        List<ProductDTO> productDTOS = productService.getAllProductsByPagination(sortBy,pageNo);
        return ResponseEntity.ok(productDTOS);
    }

    @GetMapping("/allProducts/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id){
        ProductDTO productDTO = productService.getProductById(id);
        return ResponseEntity.ok(productDTO);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductDTO>> searchProductsByTitle(
            @RequestParam String title,
            @RequestParam(defaultValue = "0") Integer pageNo,
            @RequestParam(defaultValue = "id") String sortBy
    )
    {
        List<ProductDTO> products = productService.searchProductsByTitle(title,pageNo,sortBy);
        return ResponseEntity.ok(products);
    }


    @PostMapping("/addProduct")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody @Valid ProductDTO productDTO){
        ProductDTO dto = productService.addProduct(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }


}
