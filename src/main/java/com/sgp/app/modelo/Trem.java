package com.sgp.app.modelo;

public class Trem {
    private String nome;
    public String cor;
    private int anoProducao;
    private int quantidadePassageiros;

    public Trem() {
    }

    public Trem(String nome, String cor, int anoProducao) {
        this.nome = nome;
        this.cor = cor;
        this.anoProducao = anoProducao;
        this.quantidadePassageiros = 0;
    }

    public Trem(String nome, String cor, int anoProducao, int quantidadePassageiros) {
        this.nome = nome;
        this.cor = cor;
        this.anoProducao = anoProducao;
        this.quantidadePassageiros = quantidadePassageiros;
    }

    public void apito() {
        System.out.println("\nPiuuiiii");
    }

    public String getNome(){
        return nome;
    }

    public String getCor(){
        return cor;
    }

    public int getAnoproducao(){
        return anoProducao;
    }

    public int getQuantidadePassageiros(){
        return quantidadePassageiros;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setAnoproducao(int anoProducao) {
        this.anoProducao = anoProducao;
    }

    public void setQuantidadePassageiros(int quantidadePassageiros) {
        this.quantidadePassageiros = quantidadePassageiros;
    }

    @Override
    public String toString() {
        return "\nnome: " + nome + "\ncor: " + cor + "\nano de producao: " + anoProducao + "\nquantidade de passageiros: " + quantidadePassageiros + "";
    }
}

