package com.farmacia.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Venda extends PanacheEntity {
    
    @ManyToOne
    public Cliente cliente;
    
    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL)
    public List<ItemVenda> itens;
    
    public BigDecimal valorTotal;
    public LocalDateTime dataVenda;
    
    public Venda() {}
    
    public Venda(Cliente cliente, BigDecimal valorTotal) {
        this.cliente = cliente;
        this.valorTotal = valorTotal;
        this.dataVenda = LocalDateTime.now();
    }
}
