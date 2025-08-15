package com.programacao.web.fatec.Api_aula.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    
    @GetMapping("/testeCliente1")
    public String listarClientes(){
        return "Teste Cliente";
    }

    @GetMapping("/testeCliente2")
    public String testeCliente2(){
        return "Teste Cliente 2";
    }
}
