package models;

import enums.Cargo;

public class Candidato extends Pessoa { //implementa a classe Pessoa
    private Cargo cargo; //encapsulamento dos atributos
    private int numero;
    private int votos = 0;

    public Candidato(String nome, int numero, Cargo cargo) {
        super(nome);
        this.numero = numero;
        this.cargo = cargo;
        this.votos = 0;
    }

    public void zerarVotos() {
    this.votos = 0;
}

    public int getNumero() {
        return numero;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public int getVotos() {
        return votos;
    }

    public void adicionarVoto() {
        this.votos++;
    }

    @Override
    public String getTipo() {
        return "Candidato";
    }
}
