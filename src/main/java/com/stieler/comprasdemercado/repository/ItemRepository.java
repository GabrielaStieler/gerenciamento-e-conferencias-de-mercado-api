package com.stieler.comprasdemercado.repository;

import com.stieler.comprasdemercado.domain.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> { //extends é pra herdar funcionalidades de outra classe/biblioteca, ali entre <> temos os seguintes parametros: nossa entidade Item e nosso tipo da primarykey

    @Query("""
            SELECT i FROM ITEM i
            """)
    List<Item> findAll(); //estamos criando uma query para buscarmos todas as linhas da nossa entidade Item, ela irá nos retornar uma LISTA de todos os Itens existentes na nossa tabela

    @Query("""
            SELECT i FROM ITEM i
            WHERE i.descricao LIKE %desc%
            """)
    Item findByDescricao(String desc);//este retorna somente 1 Item da nossa tabela de acordo com o nosso parametro que iremos passar, pesquisando na coluna DESCRICAO

    @Modifying //identificamos que haverá modificação na tabela, usado geralmente com updates e deletes
    @Query("""
            DELETE FROM ITEM i WHERE i.descricao = :desc
            """)
    void excluirByDescricao(String desc); //aqui ele nao retorna nada, pois somente estou excluindo um item

}
