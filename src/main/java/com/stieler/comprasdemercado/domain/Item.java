package com.stieler.comprasdemercado.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity(name="ITEM") //aqui eu determino que minha classe Item é uma entidade(tabela, assim como num banco de dados)
@Setter //usamos devido as nossas variaveis privadas, set é usado normalmente para definir valores
@Getter //get são usados para ler valores, achei isso aqui maravilhoso, porque nao polui a tela
public class Item {

    @Id //aqui identifico que é primarykey da minha tabela
    @GeneratedValue //pedindo pra minha aplicação gerar um numero automaticamente pro meu ID
    @Column(name="COD_ITEM")//coluna da minha tabela/entidade Item
    private Long id; //long tem maior capacidade de armazenamento do que o integer

    @Column(name="DESCRICAO", nullable = false)//coluna da minha tabela/entidade Item
    private String descricao;

    @Column(name="VALOR", nullable = false)//coluna da minha tabela/entidade Item
    private BigDecimal valor; //tipo de variavel para tratar valores monetarios

}
