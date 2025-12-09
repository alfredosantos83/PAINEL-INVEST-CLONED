



package com.caixa.invest.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/simulacoes/por-produto-dia")
public class SimulacoesPorProdutoDiaController {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSimulacoesPorProdutoDia() {
      List<com.caixa.invest.domain.Simulation> simulacoes = com.caixa.invest.domain.Simulation.listAll();
      var agrupado = simulacoes.stream().collect(
        java.util.stream.Collectors.groupingBy(
          sim -> (sim.getProduct() != null ? sim.getProduct().getNome() : "")
            + "|" + (sim.getDataSimulacao() != null ? sim.getDataSimulacao().toLocalDate().toString() : "")
        )
      );
      var result = agrupado.entrySet().stream().map(entry -> {
        var keyParts = entry.getKey().split("\\|");
        var lista = entry.getValue();
        double media = lista.stream().mapToDouble(s -> s.getValorFinal() != null ? s.getValorFinal().doubleValue() : 0.0).average().orElse(0.0);
        int qtd = lista.size();
        var map = new java.util.LinkedHashMap<String, Object>();
        map.put("produto", keyParts[0]);
        map.put("data", keyParts.length > 1 ? keyParts[1] : "");
        map.put("quantidadeSimulacoes", qtd);
        map.put("mediaValorFinal", media);
        return map;
      }).toList();
      return Response.ok(result).build();
    }
}
