package com.farmacia.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Fornecedor extends PanacheEntity {
    
    public String nome;
    public String cnpj;
    public String telefone;
    public String email;
    public String endereco;
    
    public Fornecedor() {}
    
    public Fornecedor(String nome, String cnpj, String telefone, String email, String endereco) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }
}
