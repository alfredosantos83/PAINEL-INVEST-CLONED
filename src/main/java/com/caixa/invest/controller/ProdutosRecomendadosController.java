package com.caixa.invest.controller;
import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/produtos-recomendados")
public class ProdutosRecomendadosController {

    @GET
    @Path("/{perfil}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getProdutosRecomendados(@PathParam("perfil") Long clienteId) {
        List<com.caixa.invest.domain.Product> produtos = com.caixa.invest.domain.Product.list("client.id = ?1", clienteId);
        var result = produtos.stream().map(product -> {
            var map = new java.util.LinkedHashMap<String, Object>();
            map.put("id", product.getId());
            map.put("nome", product.getNome());
            map.put("tipo", product.getTipo() != null ? product.getTipo().name() : null);
            map.put("rentabilidade", product.getRentabilidade());
            map.put("risco", product.getRisco() != null ? product.getRisco().name() : null);
            map.put("riscoDescricao", product.getRisco() != null ? product.getRisco().getDescricao() : null);
            return map;
        }).toList();
        return Response.ok(result).build();
    }
}
