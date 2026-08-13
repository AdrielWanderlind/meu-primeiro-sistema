package br.com.meusistema.main;

import br.com.meusistema.model.Carro;

public class Sistema {
    public static void main(String[] args) {
        System.out.println("Iniciando o sistema...");
        // Criando o objeto (Construindo o Carro 1)
        Carro meuCarro = new Carro();
        meuCarro.setModelo("Fusca");
        meuCarro.setCor("azul");
        // Chamando o método (Comportamento)
        meuCarro.buzinar();
        
        // Construindo carro 1(objeto)
        Carro meuCarro2 = new Carro();
        meuCarro2.setModelo("Porsche");
        meuCarro2.setCor("Vermelho");
        // Chamando o método que está em Carro.java
        meuCarro2.buzinar();
    }
}
