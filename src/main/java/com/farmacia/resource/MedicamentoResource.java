package com.farmacia.resource;

import com.farmacia.entity.Medicamento;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/medicamentos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MedicamentoResource {

    @GET
    public List<Medicamento> listarTodos() {
        return Medicamento.listAll();
    }
    
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Medicamento medicamento = Medicamento.findById(id);
        if (medicamento == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(medicamento).build();
    }
    
    @POST
    @Transactional
    public Response criar(Medicamento medicamento) {
        medicamento.persist();
        return Response.status(Response.Status.CREATED).entity(medicamento).build();
    }
    
    @PUT
    @Path("/{id}")
    @Transactional
    public Response atualizar(@PathParam("id") Long id, Medicamento medicamentoAtualizado) {
        Medicamento medicamento = Medicamento.findById(id);
        if (medicamento == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        medicamento.nome = medicamentoAtualizado.nome;
        medicamento.fabricante = medicamentoAtualizado.fabricante;
        medicamento.preco = medicamentoAtualizado.preco;
        medicamento.estoque = medicamentoAtualizado.estoque;
        medicamento.prescricaoNecessaria = medicamentoAtualizado.prescricaoNecessaria;
        medicamento.principioAtivo = medicamentoAtualizado.principioAtivo;
        
        return Response.ok(medicamento).build();
    }
    
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deletar(@PathParam("id") Long id) {
        boolean deleted = Medicamento.deleteById(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
