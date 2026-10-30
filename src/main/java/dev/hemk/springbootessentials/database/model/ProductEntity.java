package dev.hemk.springbootessentials.database.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

public class ProductEntity {

    private Integer id;
    private String nome;
    private BigDecimal preco;
    private int quantidade;

}
