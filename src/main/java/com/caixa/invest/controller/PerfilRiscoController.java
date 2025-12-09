package com.caixa.invest.controller;
import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/perfil-risco")
public class PerfilRiscoController {

    @GET
    @Path("/{clienteId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPerfilRisco(@PathParam("clienteId") Long clienteId) {
        List<com.caixa.invest.domain.Client> clientes = com.caixa.invest.domain.Client.list("id = ?1", clienteId);
        var result = clientes.stream().map(client -> {
            var map = new java.util.LinkedHashMap<String, Object>();
            map.put("id", client.getId());
            map.put("perfilRisco", client.getPerfilRisco() != null ? client.getPerfilRisco().name() : null);
            map.put("pontuacaoRisco", client.getPontuacaoRisco());
            map.put("perfilRiscoDescricao", client.getPerfilRisco() != null ? client.getPerfilRisco().getDescricao() : null);
            return map;
        }).toList();
        return Response.ok(result).build();
    }

    private String gerarDescricaoPerfil(com.caixa.invest.domain.Client.PerfilRisco perfil) {
      if (perfil == null) return null;
      return switch (perfil) {
        case CONSERVADOR -> "Perfil focado em liquidez e segurança.";
        case MODERADO -> "Perfil equilibrado entre segurança e rentabilidade.";
        case AGRESSIVO -> "Perfil busca alta rentabilidade e maior risco.";
      };
    }
}
