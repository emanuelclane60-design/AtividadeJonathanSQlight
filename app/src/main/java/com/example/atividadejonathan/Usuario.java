package com.example.atividadejonathan;

public class Usuario {

    private int id;
    private String nome;
    private String cor;
    private String cidade;

    public Usuario() {
    }

    public Usuario(String nome, String cor, String cidade) {
        this.nome = nome;
        this.cor = cor;
        this.cidade = cidade;
    }

    public Usuario(int id, String nome, String cor, String cidade) {
        this.id = id;
        this.nome = nome;
        this.cor = cor;
        this.cidade = cidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}
