package com.mavericks.Vijay.Module3.service;

import com.mavericks.Vijay.Module3.dtos.ProductDTO;
import com.mavericks.Vijay.Module3.entities.ProductEntity;
import com.mavericks.Vijay.Module3.exceptions.ProductResourceNotFound;
import com.mavericks.Vijay.Module3.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;

import java.util.List;

@Service
public class ProductService {

    private final int PAGE_SIZE = 4;

    @Autowired
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductService(ProductRepository productRepository, ModelMapper modelMapper){
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
    }

    public List<ProductDTO> getAllProducts(String sortBy){
        return productRepository.findBy(Sort.by(Sort.Order.asc(sortBy), Sort.Order.asc("title")))
                .stream()
                .map(product -> modelMapper.map(product,ProductDTO.class))
                .toList();
    }
    public ProductDTO addProduct(ProductDTO productDTO){

        ProductEntity productEntity = modelMapper.map(productDTO, ProductEntity.class);
        ProductEntity savedEntity = productRepository.save(productEntity);
        return modelMapper.map(savedEntity,ProductDTO.class);
    }

    public ProductDTO getProductById(Long id) {

       ProductEntity productEntity = productRepository.findById(id)
               .orElseThrow(() -> new ProductResourceNotFound("No product found with this id:"+id));
       return modelMapper.map(productEntity,ProductDTO.class);
    }

    private boolean productExits(Long id){
        return productRepository.existsById(id);
    }


    public List<ProductDTO> getAllProductsByPagination(String sortBy,Integer pageNo) {

        Pageable pageable = PageRequest.of(pageNo, PAGE_SIZE, Sort.by(Sort.Order.asc(sortBy)));

        Page<ProductEntity> productPage = productRepository.findAll(pageable);
        
        return productPage.getContent()
                .stream()
                .map(p -> modelMapper.map(p, ProductDTO.class))
                .toList();
    }

    public List<ProductDTO> searchProductsByTitle(String title, Integer pageNo,String sortBy){
        Pageable pageable = PageRequest.of(pageNo,PAGE_SIZE,Sort.by(Sort.Order.asc(sortBy)));

        List<ProductEntity> products = productRepository.findByTitleContainingIgnoreCase(title,pageable);
        return products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList();
    }
}
