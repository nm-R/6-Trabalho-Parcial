package com.farmacia.resource;

import com.farmacia.entity.Fornecedor;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/fornecedores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FornecedorResource {

    @GET
    public List<Fornecedor> listarTodos() {
        return Fornecedor.listAll();
    }
    
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Fornecedor fornecedor = Fornecedor.findById(id);
        if (fornecedor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(fornecedor).build();
    }
    
    @POST
    @Transactional
    public Response criar(Fornecedor fornecedor) {
        fornecedor.persist();
        return Response.status(Response.Status.CREATED).entity(fornecedor).build();
    }
    
    @PUT
    @Path("/{id}")
    @Transactional
    public Response atualizar(@PathParam("id") Long id, Fornecedor fornecedorAtualizado) {
        Fornecedor fornecedor = Fornecedor.findById(id);
        if (fornecedor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        fornecedor.nome = fornecedorAtualizado.nome;
        fornecedor.cnpj = fornecedorAtualizado.cnpj;
        fornecedor.telefone = fornecedorAtualizado.telefone;
        fornecedor.email = fornecedorAtualizado.email;
        fornecedor.endereco = fornecedorAtualizado.endereco;
        
        return Response.ok(fornecedor).build();
    }
    
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deletar(@PathParam("id") Long id) {
        boolean deleted = Fornecedor.deleteById(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
