package com.caixa.invest.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "investments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Investment extends PanacheEntity {
    public Long getId() { return id; }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Product.TipoProduto tipo;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private BigDecimal rentabilidade;

    @Column(nullable = false)
    private LocalDate data;

    @Column(name = "prazo_meses")
    private Integer prazoMeses;

    @Enumerated(EnumType.STRING)
    private StatusInvestimento status;

    @Column(name = "data_resgate")
    private LocalDate dataResgate;

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Product.TipoProduto getTipo() { return tipo; }
    public void setTipo(Product.TipoProduto tipo) { this.tipo = tipo; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public BigDecimal getRentabilidade() { return rentabilidade; }
    public void setRentabilidade(BigDecimal rentabilidade) { this.rentabilidade = rentabilidade; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public Integer getPrazoMeses() { return prazoMeses; }
    public void setPrazoMeses(Integer prazoMeses) { this.prazoMeses = prazoMeses; }
    public StatusInvestimento getStatus() { return status; }
    public void setStatus(StatusInvestimento status) { this.status = status; }
    public LocalDate getDataResgate() { return dataResgate; }
    public void setDataResgate(LocalDate dataResgate) { this.dataResgate = dataResgate; }

    public enum StatusInvestimento {
        ATIVO,
        RESGATADO,
        VENCIDO
    }
}

