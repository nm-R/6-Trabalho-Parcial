package com.farmacia.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
public class Medicamento extends PanacheEntity {
    
    public String nome;
    public String fabricante;
    public BigDecimal preco;
    public Integer estoque;
    public Boolean prescricaoNecessaria;
    public String principioAtivo;
    
    public Medicamento() {}
    
    public Medicamento(String nome, String fabricante, BigDecimal preco, 
                      Integer estoque, Boolean prescricaoNecessaria, String principioAtivo) {
        this.nome = nome;
        this.fabricante = fabricante;
        this.preco = preco;
        this.estoque = estoque;
        this.prescricaoNecessaria = prescricaoNecessaria;
        this.principioAtivo = principioAtivo;
    }
  }
