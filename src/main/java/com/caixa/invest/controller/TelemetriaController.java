



package com.caixa.invest.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/telemetria")
public class TelemetriaController {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTelemetria() {
        List<com.caixa.invest.domain.Telemetry> telemetrias = com.caixa.invest.domain.Telemetry.listAll();
        var agrupado = telemetrias.stream().collect(
            java.util.stream.Collectors.groupingBy(
                t -> t.getServiceName()
            )
        );
        var servicos = agrupado.entrySet().stream().map(entry -> {
            var lista = entry.getValue();
            double media = lista.stream().mapToLong(t -> t.getResponseTimeMs() != null ? t.getResponseTimeMs() : 0L).average().orElse(0.0);
            int qtd = lista.size();
            var map = new java.util.LinkedHashMap<String, Object>();
            map.put("nome", entry.getKey());
            map.put("quantidadeChamadas", qtd);
            map.put("mediaTempoRespostaMs", (long) media);
            return map;
        }).toList();
        // Período: menor e maior timestamp
        var min = telemetrias.stream().map(t -> t.getTimestamp()).filter(java.util.Objects::nonNull).min(java.time.LocalDateTime::compareTo).orElse(null);
        var max = telemetrias.stream().map(t -> t.getTimestamp()).filter(java.util.Objects::nonNull).max(java.time.LocalDateTime::compareTo).orElse(null);
        var periodo = new java.util.LinkedHashMap<String, Object>();
        periodo.put("inicio", min != null ? min.toLocalDate().toString() : null);
        periodo.put("fim", max != null ? max.toLocalDate().toString() : null);
        var result = new java.util.LinkedHashMap<String, Object>();
        result.put("servicos", servicos);
        result.put("periodo", periodo);
        return Response.ok(result).build();
    }
}
