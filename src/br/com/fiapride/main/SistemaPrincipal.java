package br.com.fiapride.main;

import br.com.fiapride.model.Celular;

public class SistemaPrincipal {
    public static void main(String[] args) {
        Celular celular = new Celular("Iphone");
        celular.ligar();
        celular.tirarFoto();
        celular.desligar();
    }
}
