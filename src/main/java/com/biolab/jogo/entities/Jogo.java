package com.biolab.jogo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Jogo {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String genero;
    private Double preco;
    private LocalDate dtLancamento;

    public Jogo(){}

    public Jogo(Long id, String titulo, String genero, Double preco, LocalDate dtLancamento) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.preco = preco;
        this.dtLancamento = dtLancamento;
    }

    public Jogo(String titulo, String genero, Double preco, LocalDate dtLancamento) {
        this.titulo = titulo;
        this.genero = genero;
        this.preco = preco;
        this.dtLancamento = dtLancamento;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}

    public String getGenero() {return genero;}
    public void setGenero(String genero) {this.genero = genero;}

    public Double getPreco() {return preco;}
    public void setPreco(Double preco) {this.preco = preco;}

    public LocalDate getDtLancamento() {return dtLancamento;}
    public void setDtLancamento(LocalDate dtLancamento) {this.dtLancamento = dtLancamento;}
}
