package com.stieler.comprasdemercado.service;

import com.stieler.comprasdemercado.domain.Item;
import com.stieler.comprasdemercado.model.ItemInput;
import com.stieler.comprasdemercado.repository.ItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service //estarão presentes os meus métodos para realizar, como o nome ja diz, serviços
@RequiredArgsConstructor //gera por debaixo dos panos um construtor para os atributos que identifiquei como final, ajuda muito na poluição visual e repetição de codigo
public class ItemService {

    private final ItemRepository repository; //aqui e o RequiredArgsConstructor trabalhando no sigilo

    public Item criar(ItemInput input){ //aqui minha funcao pede um tipo ItemInput(somente descricao e valor) como parametro e me retora um Item
        Item item = new Item(); //nao podemos usar o constructos com entidades/dados, o constructor é usado para beans(serviço unico na minha aplicacao) porque é algo fixo, agora no caso do meu item, que é um registro especifico e maleavel, logo nao se usa
        item.setDescricao(input.getDescricao()); //estou definindo meu novo item com a descricao que peguei com meu input
        item.setValor(input.getValor()); //faço o mesmo para o valor
        return repository.save(item); //e pronto, recebi os valores no meu input e os salvei no meu novo item que será armazenado no meu repositorio
    }

    public List<Item> mostrar(){ //me retorna uma lista de itens
        return repository.findAll(); //procura por todos os itens presentes no meu repositorio
    }

    public Item procurar(String desc){ //ele vai receber um valor para procurar um item pela sua descricao e me retornar este item
        return repository.findByDescricao(desc);
    }

    public void deletar(){ //deleto todos os meus itens do repositorio
        repository.deleteAll();
    }

    @Transactional //essa anotacao serve pra nao ter perda de dados se houver algum erro, ela garante que será feito um rollback e os dados nao serao perdidos no caminho caso haja um erro no meio do processo
    public void excluir(String desc){
        repository.excluirByDescricao(desc);
    }

}
