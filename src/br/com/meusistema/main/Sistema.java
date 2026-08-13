package br.com.meusistema.main;

import br.com.meusistema.model.Carro;

public class Sistema {
    public static void main(String[] args) {
        System.out.println("Iniciando o sistema...");
        // Criando o objeto (Construindo o Carro 1)
        Carro meuCarro = new Carro();
        meuCarro.modelo = "Fusca";
        meuCarro.cor = "Azul";
        // Chamando o método (Comportamento)
        meuCarro.buzinar();
        // Desafio Rápido: Crie um "Carro 2", de outro modelo e cor, e faça ele buzinar também;
        Carro meuCarro2 = new Carro();
        meuCarro2.modelo = "Porsche";
        meuCarro2.cor = "Vermelho";
        meuCarro2.buzinar();
    }
}
