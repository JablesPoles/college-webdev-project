package com.programacao.web.fatec.Api_aula.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    
    @GetMapping("/testeCliente1")
    public String listarClientes(){
        return "Teste Cliente";
    }

    @GetMapping("/testeCliente2/{nome}")
    public String testeCliente2(@PathVariable String nome){
        return nome;
    }

    @GetMapping("/testeNumero/{numero}")
    public String testeNumero(@PathVariable Integer numero){
        if (numero <= 18) {
            return "Seu número é menor ou igual a 18";
        } else {
            return "Seu número é maior que 18";
        }
    }
}
