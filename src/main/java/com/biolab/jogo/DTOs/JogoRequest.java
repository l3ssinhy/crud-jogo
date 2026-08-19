package com.biolab.jogo.DTOs;

import java.time.LocalDate;

public class JogoRequest {

    private String titulo;
    private String genero;
    private Double preco;
    private LocalDate dtLancamento;

    public JogoRequest(){}

    public JogoRequest(String titulo, String genero, Double preco, LocalDate dtLancamento) {
        this.titulo = titulo;
        this.genero = genero;
        this.preco = preco;
        this.dtLancamento = dtLancamento;
    }

    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}

    public String getGenero() {return genero;}
    public void setGenero(String genero) {this.genero = genero;}

    public Double getPreco() {return preco;}
    public void setPreco(Double preco) {this.preco = preco;}

    public LocalDate getDtLancamento() {return dtLancamento;}
    public void setDtLancamento(LocalDate dtLancamento) {this.dtLancamento = dtLancamento;}
}
