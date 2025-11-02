package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Predador;

public class Lagarto extends Reptil implements Predador, Corredor {

    public Lagarto(String nome, int idade, boolean venenoso) {
        super(nome, idade, venenoso);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está fazendo barulho com a cauda");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo insetos");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando insetos pequenos");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo pelo chão");
    }
}
