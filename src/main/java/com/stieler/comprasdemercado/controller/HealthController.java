package com.stieler.comprasdemercado.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller //com essa anotação minha aplicação spring compreende que esse minha classe é um controller, ou seja, ele quem vai tomar a frente das minhas urls para gerenciar meus serviços, me dando certa camada de proteção. vou usar o modelo controller, service e repository. De um modo bem simples de explicar, seria meu gerente que terá acesso a porta dos funcionários, onde ali eles terão acesso ao meu repositório pra enfim retornar ao gerente e ele vir até mim
@RequestMapping("/health") //aqui é onde eu mapeio minha url para acessar meu controller que estou usando pra checar se minha aplicação está funcionando, como eu terei outros controllers, isso será bem importante.
public class HealthController {

    @GetMapping("/vida")
    public ResponseEntity vida(){ //o ResponseEntity serve para retorno de respostas http, como status code "200 OK" ou "404 not found", cabeçalhos que passam metadados ou tokens, e também um corpo de visualização que retorna em JSON
        return ResponseEntity.ok("OK!");//aqui, por exemplo, ele me retorna a mensagem OK! quando eu consigo acessar meu metodo vida, junto com o codigo de status 200 OK
    }

}
