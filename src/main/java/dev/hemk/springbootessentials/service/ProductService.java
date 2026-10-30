package dev.hemk.springbootessentials.service;

import dev.hemk.springbootessentials.database.model.ProductEntity;
import dev.hemk.springbootessentials.dto.ProductDto;
import dev.hemk.springbootessentials.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ProductService {

    private static final List<ProductEntity> PRODUCTS = new ArrayList<>();

    static {
        PRODUCTS.add(ProductEntity.builder()
                        .id(1)
                        .nome("Notebook")
                        .preco(new BigDecimal(5000))
                        .quantidade(2)
                        .build());
        PRODUCTS.add(ProductEntity.builder()
                .id(2)
                .nome("Computer")
                .preco(new BigDecimal(7000))
                .quantidade(5)
                .build());
    }

    public List<ProductEntity> findAll() {
        return new ArrayList<>(PRODUCTS);
    }

    public ProductEntity findById(Integer id) throws NotFoundException {

        return PRODUCTS.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Product not found"));

    }

    public ProductEntity createProduct(ProductDto productDto) {

        Integer id = PRODUCTS.stream()
                .mapToInt(ProductEntity::getId)
                .max()
                .orElse(0) + 1;

        ProductEntity newProduct = ProductEntity.builder()
                .id(id)
                .nome(productDto.getNome())
                .preco(productDto.getPreco())
                .quantidade(productDto.getQuantidade())
                .build();
        PRODUCTS.add(newProduct);

        return newProduct;
    }

    public ProductEntity updateProduct(ProductDto productDto, Integer id) throws NotFoundException {

        ProductEntity product = findById(id);

        product.setNome(productDto.getNome());
        product.setPreco(productDto.getPreco());
        product.setQuantidade(productDto.getQuantidade());

        return product;
    }

    public void deleteProduct(Integer id) throws NotFoundException {
        ProductEntity product = findById(id);
        PRODUCTS.remove(product);
    }
}
