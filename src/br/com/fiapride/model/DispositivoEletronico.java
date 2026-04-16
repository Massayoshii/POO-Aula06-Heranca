package br.com.fiapride.model;

public class DispositivoEletronico {
    private String marca;
    private boolean ligado;

    public DispositivoEletronico(String marca) {
        this.marca = marca;
    }

    public void ligar(){
       ligado = true;
        System.out.println("Dispositivo Ligado!");
    }

    public void desligar(){
        ligado = false;
        System.out.println("Dispositivo desligado!");
    }

    public String getMarca() {
        return marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }
}
