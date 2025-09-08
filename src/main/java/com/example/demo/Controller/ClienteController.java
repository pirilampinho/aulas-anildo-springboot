package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @GetMapping
    public String olaCliente() {
        return "Olá Cliente!!";
    }

    @PostMapping("/add")
    public String addCliente() {
        return "Adicionando cliente";
    }

}
