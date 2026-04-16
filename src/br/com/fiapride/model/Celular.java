package br.com.fiapride.model;

public class Celular extends DispositivoEletronico{
    private int bateria = 100;

    public Celular(String marca){
        super(marca);
        this.setBateria(bateria);
        System.out.println("Celular criado:"+getMarca() + " bateria="+this.bateria+"%");
    }

    public void tirarFoto(){
        if (isLigado()){
            System.out.println("Foto tirada");
            bateria -= 5;
        }else {
            System.out.println("Erro: Celular desligado");
        }
    }

    public int getBateria() {
        return bateria;
    }

    public void setBateria(int bateria) {
        if(bateria >0 && bateria <100){
            this.bateria = bateria;
        }
    }
}