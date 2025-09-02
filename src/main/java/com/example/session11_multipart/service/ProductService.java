package com.example.session11_multipart.service;

import com.example.session11_multipart.model.dto.ProductDTO;
import com.example.session11_multipart.model.entity.Product;
import com.example.session11_multipart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CloudinaryService cloudinaryService;

    public List<Product> findAll(String searchNameProduct){
        return productRepository.products(searchNameProduct);
    }

    public Product findById (Long id){
        return productRepository.findById(id);
    }
    public Product save (ProductDTO productDTO){
        Product product = convertProductDTOToProduct(productDTO);
        if(productDTO.getImage()!=null){
            String urlImage = cloudinaryService.upload(productDTO.getImage());
            product.setImage(urlImage);
        }
        return productRepository.save(product);
    }
    public Product update (ProductDTO productDTO, Long id) {
        Product oldProduct = findById(id);
       Product product = convertProductDTOToProduct(productDTO);
       product.setId(id);
       if(productDTO.getImage()!=null && !productDTO.getImage().isEmpty()) {
           String urlImage = cloudinaryService.upload(productDTO.getImage());
           product.setImage(urlImage);
       }else {
           product.setImage(oldProduct.getImage());
       }
       return productRepository.save(product);
    }
    public boolean deleteById (Long id){
        Product product = productRepository.findById(id);
        if(product!=null){
          return  productRepository.delete(product);
        }
        return false;
    }
    public Product convertProductDTOToProduct (ProductDTO productDTO){
        Product product = new Product();
        product.setProductName(productDTO.getProductName());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        product.setStatus(productDTO.isStatus());
        return product;
    }
    public ProductDTO convertProductToProductDTO (Product product){
        ProductDTO productDTO = new ProductDTO();
        productDTO.setProductName(product.getProductName());
        productDTO.setPrice(product.getPrice());
        productDTO.setStock(product.getStock());
        productDTO.isStatus();
        return productDTO;
    }



}
