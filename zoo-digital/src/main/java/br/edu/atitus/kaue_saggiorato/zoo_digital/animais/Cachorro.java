package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Nadador;

public class Cachorro extends Mamifero implements Nadador, Corredor {

    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade, true); // temPelo = true
        this.raca = raca;
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está latindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo sua ração");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo atrás da bolinha");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando estilo cachorrinho");
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}
