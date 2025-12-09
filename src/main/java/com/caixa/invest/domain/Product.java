package com.caixa.invest.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.*;

import javax.annotation.processing.Generated;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Product extends PanacheEntity {
    public Long getId() { return id; }

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoProduto tipo;

    @Column(nullable = false)
    private BigDecimal rentabilidade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelRisco risco;

    @Column(name = "prazo_minimo_meses")
    private Integer prazoMinimoMeses;

    @Column(name = "prazo_maximo_meses")
    private Integer prazoMaximoMeses;

    @Column(name = "valor_minimo")
    private BigDecimal valorMinimo;

    @Column(name = "valor_maximo")
    private BigDecimal valorMaximo;

    @Column(name = "ativo")
    private Boolean ativo;

    @Column(name = "liquidez_dias")
    private Integer liquidezDias;

    private String descricao;
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public TipoProduto getTipo() { return tipo; }
        public void setTipo(TipoProduto tipo) { this.tipo = tipo; }
        public BigDecimal getRentabilidade() { return rentabilidade; }
        public void setRentabilidade(BigDecimal rentabilidade) { this.rentabilidade = rentabilidade; }
        public NivelRisco getRisco() { return risco; }
        public void setRisco(NivelRisco risco) { this.risco = risco; }
        public Integer getPrazoMinimoMeses() { return prazoMinimoMeses; }
        public void setPrazoMinimoMeses(Integer prazoMinimoMeses) { this.prazoMinimoMeses = prazoMinimoMeses; }
        public Integer getPrazoMaximoMeses() { return prazoMaximoMeses; }
        public void setPrazoMaximoMeses(Integer prazoMaximoMeses) { this.prazoMaximoMeses = prazoMaximoMeses; }
        public BigDecimal getValorMinimo() { return valorMinimo; }
        public void setValorMinimo(BigDecimal valorMinimo) { this.valorMinimo = valorMinimo; }
        public BigDecimal getValorMaximo() { return valorMaximo; }
        public void setValorMaximo(BigDecimal valorMaximo) { this.valorMaximo = valorMaximo; }
        public Boolean getAtivo() { return ativo; }
        public void setAtivo(Boolean ativo) { this.ativo = ativo; }
        public Integer getLiquidezDias() { return liquidezDias; }
        public void setLiquidezDias(Integer liquidezDias) { this.liquidezDias = liquidezDias; }
        public String getDescricao() { return descricao; }
        public void setDescricao(String descricao) { this.descricao = descricao; }

    public enum TipoProduto {
        CDB,
        LCI,
        LCA,
        TESOURO_DIRETO,
        FUNDO,
        FUNDO_MULTIMERCADO,
        FUNDO_RENDA_FIXA,
        FUNDO_ACOES,
        POUPANCA
    }

    public enum NivelRisco {
        BAIXO,
        MEDIO,
        ALTO;

        public String getDescricao() {
            switch (this) {
                case BAIXO: return "Baixo";
                case MEDIO: return "Médio";
                case ALTO: return "Alto";
                default: return this.name();
            }
        }
    }

    @Generated("JPA")
    @PrePersist
    public void prePersist() {
        if (this.ativo == null) {
            this.ativo = true;
        }
    }
}

