package dev.hemk.springbootessentials.controller;

import dev.hemk.springbootessentials.database.model.ProductEntity;
import dev.hemk.springbootessentials.dto.ProductDto;
import dev.hemk.springbootessentials.exception.NotFoundException;
import dev.hemk.springbootessentials.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/products")
@RequiredArgsConstructor
public class ProductController {

//    @Autowired
//    private ProductService productService;

    private final ProductService productService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductEntity> findAll(){
        return productService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductEntity findById(@PathVariable Integer id) throws NotFoundException {
        return productService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductEntity createProduct(@RequestBody ProductDto productDto){
        return productService.createProduct(productDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductEntity updateProduct(@PathVariable Integer id,@RequestBody ProductDto productDto) throws NotFoundException {
        return productService.updateProduct(productDto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Integer id) throws NotFoundException {
        productService.deleteProduct(id);
    }

}
