package com.caixa.invest.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.*;

import javax.annotation.processing.Generated;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "simulations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Simulation extends PanacheEntity {
    public Long getId() { return id; }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "valor_investido", nullable = false)
    private BigDecimal valorInvestido;

    @Column(name = "valor_final", nullable = false)
    private BigDecimal valorFinal;

    @Column(name = "rentabilidade_efetiva", nullable = false)
    private BigDecimal rentabilidadeEfetiva;

    @Column(name = "prazo_meses", nullable = false)
    private Integer prazoMeses;

    @Column(name = "data_simulacao", nullable = false, updatable = false)
    private LocalDateTime dataSimulacao;

    @Column(name = "imposto_renda")
    private BigDecimal impostoRenda;

    @Column(name = "valor_liquido")
    private BigDecimal valorLiquido;

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public BigDecimal getValorInvestido() { return valorInvestido; }
    public void setValorInvestido(BigDecimal valorInvestido) { this.valorInvestido = valorInvestido; }
    public BigDecimal getValorFinal() { return valorFinal; }
    public void setValorFinal(BigDecimal valorFinal) { this.valorFinal = valorFinal; }
    public BigDecimal getRentabilidadeEfetiva() { return rentabilidadeEfetiva; }
    public void setRentabilidadeEfetiva(BigDecimal rentabilidadeEfetiva) { this.rentabilidadeEfetiva = rentabilidadeEfetiva; }
    public Integer getPrazoMeses() { return prazoMeses; }
    public void setPrazoMeses(Integer prazoMeses) { this.prazoMeses = prazoMeses; }
    public LocalDateTime getDataSimulacao() { return dataSimulacao; }
    public void setDataSimulacao(LocalDateTime dataSimulacao) { this.dataSimulacao = dataSimulacao; }
    public BigDecimal getImpostoRenda() { return impostoRenda; }
    public void setImpostoRenda(BigDecimal impostoRenda) { this.impostoRenda = impostoRenda; }
    public BigDecimal getValorLiquido() { return valorLiquido; }
    public void setValorLiquido(BigDecimal valorLiquido) { this.valorLiquido = valorLiquido; }

    @Generated("JPA")
    @PrePersist
    public void prePersist() {
        if (this.dataSimulacao == null) {
            this.dataSimulacao = LocalDateTime.now();
        }
    }
}
