package com.stieler.comprasdemercado.controller;

import com.stieler.comprasdemercado.domain.Item;
import com.stieler.comprasdemercado.model.ItemInput;
import com.stieler.comprasdemercado.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller //identifica que essa minha classe fica a frente para receber requisicoes http, basicamente ele que toma a frente
@RequestMapping("/item") //aqui eu redireciono meu controller para todos os metodos que influenciam nos Itens
@RequiredArgsConstructor //gera por debaixo dos panos um construtor para os atributos que identifiquei como final, ajuda muito na poluição visual e repetição de codigo
public class ItemController {

    private final ItemService service; //aqui e o RequiredArgsConstructor trabalhando no sigilo

    @PostMapping("/criar")//eu uso pra direcionar para meu metodo quando eu for testar no postman (endereço da minha api) e qual tipo de servico crud ele fara
    public ResponseEntity<Item> criarItem(@RequestBody @Valid ItemInput input){ //o RequestBody serve para objetos mais complexos e o Valid, como o nome ja diz, valida os dados para saber se prossegue com o codigo, e somente funciona se eu tenho regras no meu ItemInput, como o @NotNull ou @NotEmpty que estou utilizando
        return ResponseEntity.ok().body(service.criar(input));
    }

    @GetMapping("/mostrar")
    public ResponseEntity<List<Item>> mostrarItens(){
        return ResponseEntity.ok().body(service.mostrar());
    }

    @GetMapping("/mostrar-por-descricao")
    public ResponseEntity<Item> mostrarItemSelecionado(@RequestParam String desc){ //a anotação de request param(etro) serve pro que o nome ja diz, passar somente um parametro simples e nao ter que pedir mais informações como um request body que é mais complexo
        return  ResponseEntity.ok().body(service.procurar(desc));
    }

    @DeleteMapping("/deletar-tudo")
    public ResponseEntity deletarItens(){
        service.deletar();
        return ResponseEntity.ok().body("Você deletou toda a tabela de Itens."); //eu vi que se eu nao quiser retornar alguma mensagem no corpo, eu posso informar ResponseEntity.noContent().build()
    }

    @DeleteMapping("/deletar-por-descricao")
    public ResponseEntity<String> deletarItemSelecionado(@RequestParam String desc){
        service.excluir(desc);
        return ResponseEntity.ok().body("Item: "+ desc + " foi deletado com sucesso!");
    }

}
