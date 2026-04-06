package com.stieler.comprasdemercado.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

import java.math.BigDecimal; //bigdecimal é um tipo de variavel para tratar valores monetários

@Getter //usamos getters para acessar as nossas variaveis que estão privadas
public class ItemInput {

    @NotNull(message = "O campo Descrição não pode ser nulo!")
    @NotEmpty(message = "Você deve preencher o campo Descrição.")//não permite que faça a adição com o campo vazio, por exemplo, ""
    private String descricao;

    @NotNull(message = "O campo Valor não pode ser nulo!") //não permite que o campo de valor seja criado com nulo
    @Positive(message = "O valor cadastrado precisa ser maior que zero.") //somente valores de 0 < x
    private BigDecimal valor;
}
