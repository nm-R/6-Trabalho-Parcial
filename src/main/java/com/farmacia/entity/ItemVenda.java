
package com.farmacia.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;

@Entity
public class ItemVenda extends PanacheEntity {
    
    @ManyToOne
    public Venda venda;
    
    @ManyToOne
    public Medicamento medicamento;
    
    public Integer quantidade;
    public BigDecimal precoUnitario;
    
    public ItemVenda() {}
    
    public ItemVenda(Venda venda, Medicamento medicamento, Integer quantidade, BigDecimal precoUnitario) {
        this.venda = venda;
        this.medicamento = medicamento;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }
}
