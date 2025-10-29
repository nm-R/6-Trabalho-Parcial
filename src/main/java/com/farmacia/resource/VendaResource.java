package com.farmacia.resource;

import com.farmacia.entity.Venda;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/vendas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VendaResource {

    @GET
    public List<Venda> listarTodas() {
        return Venda.listAll();
    }
    
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Venda venda = Venda.findById(id);
        if (venda == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(venda).build();
    }
    
    @POST
    @Transactional
    public Response criar(Venda venda) {
        venda.persist();
        return Response.status(Response.Status.CREATED).entity(venda).build();
    }
    
    @PUT
    @Path("/{id}")
    @Transactional
    public Response atualizar(@PathParam("id") Long id, Venda vendaAtualizada) {
        Venda venda = Venda.findById(id);
        if (venda == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        venda.cliente = vendaAtualizada.cliente;
        venda.itens = vendaAtualizada.itens;
        venda.valorTotal = vendaAtualizada.valorTotal;
        venda.dataVenda = vendaAtualizada.dataVenda;
        
        return Response.ok(venda).build();
    }
    
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deletar(@PathParam("id") Long id) {
        boolean deleted = Venda.deleteById(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
