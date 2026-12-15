package com.webshop.sftWebshop.controllers;

import com.webshop.sftWebshop.DTOs.ProductCreationForm;
import com.webshop.sftWebshop.DTOs.ProductDTO;
import com.webshop.sftWebshop.config.CurrentUserProvider;
import com.webshop.sftWebshop.enums.OperationStatus;
import com.webshop.sftWebshop.interfaces.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final IProductService productService;
    private final CurrentUserProvider currentUserProvider;


    @PostMapping("/save")
    public ResponseEntity<HttpStatus> saveProduct(@Valid @RequestBody ProductCreationForm form) throws AccessDeniedException {

        Integer userId = currentUserProvider.getUserId();
productService.saveProduct(form, userId);

return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(HttpStatus.CREATED);
    }

    @GetMapping("/{title}")
    public ResponseEntity<List<ProductDTO>> findProduct(@PathVariable("title") String title){
        List<ProductDTO> productDTOS = productService.searchProductsByTitle(title);
       return ResponseEntity.ok(productDTOS);
    }

    @DeleteMapping("/delete/{id}")
public ResponseEntity<HttpStatus> deleteProduct(@PathVariable("id") Integer productId) throws AccessDeniedException {

        Integer userId = currentUserProvider.getUserId();

       OperationStatus operationStatus = productService.deleteProduct(productId, userId);

       if(operationStatus.equals(OperationStatus.SUCCESSFUL)){
           return ResponseEntity
                   .status(HttpStatus.OK)
                   .body(HttpStatus.OK);
       }else{
           return ResponseEntity
                   .status(HttpStatus.FORBIDDEN)
                   .body(HttpStatus.FORBIDDEN);
       }

    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductDTO>> findAllProducts(){
        List<ProductDTO> productDTOS = productService.findAllProducts();
        return ResponseEntity.ok(productDTOS);
    }

    @GetMapping("/my")
    public ResponseEntity<List<ProductDTO>> findOwnProducts() throws AccessDeniedException {
        List<ProductDTO> productDTOS = productService.findProductsByUserId(currentUserProvider.getUserId());

        return ResponseEntity.ok(productDTOS);
    }
}
