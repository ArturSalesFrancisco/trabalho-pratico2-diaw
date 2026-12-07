package com.locadora.sistema_aluguel_carros.model;

public class RendimentoEmpregador {
    private String entidadeEmpregadora;
    private Double valorRendimento;

    public RendimentoEmpregador() {}

    public RendimentoEmpregador(String entidadeEmpregadora, Double valorRendimento) {
        this.entidadeEmpregadora = entidadeEmpregadora;
        this.valorRendimento = valorRendimento;
    }

    public String getEntidadeEmpregadora() {
        return entidadeEmpregadora;
    }

    public void setEntidadeEmpregadora(String entidadeEmpregadora) {
        this.entidadeEmpregadora = entidadeEmpregadora;
    }

    public Double getValorRendimento() {
        return valorRendimento;
    }

    public void setValorRendimento(Double valorRendimento) {
        this.valorRendimento = valorRendimento;
    }
}