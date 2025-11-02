package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Nadador;

public class Traira extends Peixe implements Nadador {

    public Traira(String nome, int idade) {
        super(nome, idade, "Doce"); // tipo de água
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está borbulhando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo lambaris");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando no rio");
    }
}
