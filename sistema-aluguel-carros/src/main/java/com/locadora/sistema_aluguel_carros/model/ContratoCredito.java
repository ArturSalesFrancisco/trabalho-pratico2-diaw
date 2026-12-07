package com.locadora.sistema_aluguel_carros.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Document(collection = "contratos_credito")
public class ContratoCredito {

    @Id
    private String id;

    private String pedidoId;
    private String pedidoResumo;
    private String bancoId;
    private String bancoNome;
    private BigDecimal valorFinanciado;
    private Integer prazoMeses;
    private SituacaoCredito situacao = SituacaoCredito.EM_ANALISE;
    private LocalDate dataCriacao;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getPedidoResumo() {
        return pedidoResumo;
    }

    public void setPedidoResumo(String pedidoResumo) {
        this.pedidoResumo = pedidoResumo;
    }

    public String getBancoId() {
        return bancoId;
    }

    public void setBancoId(String bancoId) {
        this.bancoId = bancoId;
    }

    public String getBancoNome() {
        return bancoNome;
    }

    public void setBancoNome(String bancoNome) {
        this.bancoNome = bancoNome;
    }

    public BigDecimal getValorFinanciado() {
        return valorFinanciado;
    }

    public void setValorFinanciado(BigDecimal valorFinanciado) {
        this.valorFinanciado = valorFinanciado;
    }

    public Integer getPrazoMeses() {
        return prazoMeses;
    }

    public void setPrazoMeses(Integer prazoMeses) {
        this.prazoMeses = prazoMeses;
    }

    public SituacaoCredito getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoCredito situacao) {
        this.situacao = situacao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}