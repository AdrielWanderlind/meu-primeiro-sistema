package br.com.meusistema.model;

public class Carro {
    //atributos
    private String modelo;
    private String cor;
    private int velocidade = -500;

    // getters e setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        if (velocidade < 0) {
            System.out.println("Erro: velocidade não pode ser negativa");
        } else {
            this.velocidade = velocidade;
        }
        this.velocidade = velocidade;
    }

    // criando o método que será chamado em sistema.java
    public void buzinar() {
        System.out.println("O " + modelo + " " + cor + " fez: BIIII BIIII!");
    }
}