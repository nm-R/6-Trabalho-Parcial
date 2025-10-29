package com.farmacia.resource;

import com.farmacia.entity.ItemVenda;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/itens-venda")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ItemVendaResource {

    @GET
    public List<ItemVenda> listarTodos() {
        return ItemVenda.listAll();
    }
    
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        ItemVenda item = ItemVenda.findById(id);
        if (item == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(item).build();
    }
    
    @POST
    @Transactional
    public Response criar(ItemVenda item) {
        item.persist();
        return Response.status(Response.Status.CREATED).entity(item).build();
    }
    
    @PUT
    @Path("/{id}")
    @Transactional
    public Response atualizar(@PathParam("id") Long id, ItemVenda itemAtualizado) {
        ItemVenda item = ItemVenda.findById(id);
        if (item == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        item.venda = itemAtualizado.venda;
        item.medicamento = itemAtualizado.medicamento;
        item.quantidade = itemAtualizado.quantidade;
        item.precoUnitario = itemAtualizado.precoUnitario;
        
        return Response.ok(item).build();
    }
    
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deletar(@PathParam("id") Long id) {
        boolean deleted = ItemVenda.deleteById(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
