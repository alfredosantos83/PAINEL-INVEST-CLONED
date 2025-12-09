package com.caixa.invest.controller;
import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/investimentos")
public class InvestimentosController {

    @GET
    @Path("/{clienteId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getInvestimentos(@PathParam("clienteId") Long clienteId) {
        List<com.caixa.invest.domain.Investment> investimentos = com.caixa.invest.domain.Investment.list("client.id = ?1", clienteId);
        var result = investimentos.stream().map(investment -> {
            var map = new java.util.LinkedHashMap<String, Object>();
            map.put("id", investment.getId());
            map.put("tipo", investment.getTipo() != null ? investment.getTipo().name() : null);
            map.put("valor", investment.getValor());
            map.put("rentabilidade", investment.getRentabilidade());
            map.put("data", investment.getData());
            map.put("prazoMeses", investment.getPrazoMeses());
            map.put("status", investment.getStatus() != null ? investment.getStatus().name() : null);
            map.put("dataResgate", investment.getDataResgate());
            return map;
        }).toList();
        return Response.ok(result).build();
    }
}
