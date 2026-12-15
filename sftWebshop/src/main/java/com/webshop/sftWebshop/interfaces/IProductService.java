package com.webshop.sftWebshop.interfaces;

import com.webshop.sftWebshop.DTOs.ProductCreationForm;
import com.webshop.sftWebshop.DTOs.ProductDTO;
import com.webshop.sftWebshop.enums.OperationStatus;
import com.webshop.sftWebshop.models.Product;

import java.util.List;

public interface IProductService {
    void saveProduct(ProductCreationForm form, Integer userId);
    List<ProductDTO> searchProductsByTitle(String title);
    OperationStatus deleteProduct(Integer productId, Integer userId);
    List<ProductDTO> findAllProducts();
    List<ProductDTO> findProductsByUserId(Integer userId);
}
