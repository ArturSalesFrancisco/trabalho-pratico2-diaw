package com.locadora.sistema_aluguel_carros.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "veiculos")
public class Veiculo {

    @Id
    private String id;

    private String marca;
    private String modelo;
    private String matriculaIdentificador;
    private String placa;
    private Integer ano;
    private BigDecimal valorDiaria;
    private TipoProprietario proprietarioTipo = TipoProprietario.EMPRESA;
    private String proprietarioNome;
    private StatusVeiculo status = StatusVeiculo.DISPONIVEL;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMatriculaIdentificador() {
        return matriculaIdentificador;
    }

    public void setMatriculaIdentificador(String matriculaIdentificador) {
        this.matriculaIdentificador = matriculaIdentificador;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public BigDecimal getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(BigDecimal valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public TipoProprietario getProprietarioTipo() {
        return proprietarioTipo;
    }

    public void setProprietarioTipo(TipoProprietario proprietarioTipo) {
        this.proprietarioTipo = proprietarioTipo;
    }

    public String getProprietarioNome() {
        return proprietarioNome;
    }

    public void setProprietarioNome(String proprietarioNome) {
        this.proprietarioNome = proprietarioNome;
    }

    public StatusVeiculo getStatus() {
        return status;
    }

    public void setStatus(StatusVeiculo status) {
        this.status = status;
    }
}