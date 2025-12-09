
package com.caixa.invest.controller;


import com.caixa.invest.domain.Simulation;
import com.caixa.invest.domain.Client;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import com.caixa.invest.dto.request.SimulacaoRequest;
import com.caixa.invest.dto.response.SimulacaoResponse;
import com.caixa.invest.domain.Product;
import com.caixa.invest.service.ProductService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Path("/simular-investimento")
public class SimularInvestimentoController {

    @Inject
    ProductService productService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response simularInvestimento(@Valid SimulacaoRequest request) {
        // Buscar cliente
        Client client = Client.findById(request.getClienteId());
        if (client == null) {
            return Response.status(Response.Status.BAD_REQUEST)
              .entity("Cliente não encontrado").build();
        }
        // Buscar produtos ativos do tipo
        Product.TipoProduto tipoProdutoEnum;
        try {
            tipoProdutoEnum = Product.TipoProduto.valueOf(request.getTipoProduto());
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Tipo de produto inválido").build();
        }
        List<Product> produtos = productService.findByType(tipoProdutoEnum);
        Product produtoValido = null;
        for (Product p : produtos) {
            boolean valorOk = request.getValor().compareTo(p.getValorMinimo()) >= 0 && request.getValor().compareTo(p.getValorMaximo()) <= 0;
            boolean prazoOk = request.getPrazoMeses() >= p.getPrazoMinimoMeses() && request.getPrazoMeses() <= p.getPrazoMaximoMeses();
            if (valorOk && prazoOk) {
                produtoValido = p;
                break;
            }
        }
        if (produtoValido == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Nenhum produto disponível para os parâmetros informados").build();
        }
        // Calcular resultado da simulação (exemplo simples)
        BigDecimal valorFinal = request.getValor().multiply(BigDecimal.ONE.add(produtoValido.getRentabilidade()));
        BigDecimal impostoRenda = valorFinal.subtract(request.getValor()).multiply(new BigDecimal("0.15")); // Exemplo IR 15%
        BigDecimal valorLiquido = valorFinal.subtract(impostoRenda);
        // Persistir simulação
        Simulation simulation = Simulation.builder()
          .client(client)
          .product(produtoValido)
          .valorInvestido(request.getValor())
          .valorFinal(valorFinal)
          .rentabilidadeEfetiva(produtoValido.getRentabilidade())
          .prazoMeses(request.getPrazoMeses())
          .dataSimulacao(LocalDateTime.now())
          .impostoRenda(impostoRenda)
          .valorLiquido(valorLiquido)
          .build();
        simulation.persist();
        // Montar resposta
        SimulacaoResponse response = SimulacaoResponse.builder()
            .produtoValidado(SimulacaoResponse.ProdutoValidado.builder()
                .id(produtoValido.getId())
                .nome(produtoValido.getNome())
                .tipo(produtoValido.getTipo().name())
                .rentabilidade(produtoValido.getRentabilidade())
                .risco(produtoValido.getRisco().getDescricao())
                .build())
            .resultadoSimulacao(SimulacaoResponse.ResultadoSimulacao.builder()
                .valorFinal(valorFinal)
                .rentabilidadeEfetiva(produtoValido.getRentabilidade())
                .prazoMeses(request.getPrazoMeses())
                .impostoRenda(impostoRenda)
                .valorLiquido(valorLiquido)
                .build())
            .dataSimulacao(LocalDateTime.now())
            .build();
        return Response.ok(response).build();
    }
}

