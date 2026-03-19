package com.vb.exercicio.models;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_livro")
public class LivroModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    //Requisito: ter dois atributos com campos diferente da coluna no banco
    @Column(name = "tb_titulo")
    private String titulo; // titulo do livro
    @Column(name = "tb_autor")
    private String autor; // nome do auto do livro

    private Integer anoPublicacao;

    public LivroModel(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
}
