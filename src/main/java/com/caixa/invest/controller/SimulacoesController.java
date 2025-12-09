package com.caixa.invest.controller;
import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/simulacoes")
public class SimulacoesController {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSimulacoes(@jakarta.ws.rs.QueryParam("clienteId") Long clienteId) {
        List<com.caixa.invest.domain.Simulation> simulacoes = com.caixa.invest.domain.Simulation.list("client.id = ?1", clienteId);
        var result = simulacoes.stream().map(simulation -> {
            var map = new java.util.LinkedHashMap<String, Object>();
            map.put("id", simulation.getId());
            map.put("client", simulation.getClient() != null ? simulation.getClient().getId() : null);
            map.put("product", simulation.getProduct() != null ? simulation.getProduct().getId() : null);
            map.put("valorInvestido", simulation.getValorInvestido());
            map.put("valorFinal", simulation.getValorFinal());
            map.put("prazoMeses", simulation.getPrazoMeses());
            map.put("dataSimulacao", simulation.getDataSimulacao());
            return map;
        }).toList();
        return Response.ok(result).build();
    }
}
