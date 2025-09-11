package com.demo.demo.Controller;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/venda")
public class Vendas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Data da venda é obrigatório")
    private LocalDate data;

    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id_cliente;

    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id_produto;

    private double total;

    public Vendas() {
    }

    public Vendas(LocalDate data, double total) {
        this.data = data;
        this.total = total;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public Long getId_cliente() {
        return id_cliente;
    }

    public Long getId_produto() {
        return id_produto;
    }

    @PostMapping("/add")
    public void addVenda() {
        new Vendas(LocalDate.now(), 22.5);
    }
}
