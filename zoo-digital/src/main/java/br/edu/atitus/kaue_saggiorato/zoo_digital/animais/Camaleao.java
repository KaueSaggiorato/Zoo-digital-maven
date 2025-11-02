package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Predador;

public class Camaleao extends Reptil implements Corredor, Predador {

    public Camaleao(String nome, int idade, boolean venenoso) {
        super(nome, idade, venenoso);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está fazendo barulho silencioso");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está pegando insetos com a língua");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando insetos com precisão");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está se movimentando devagar entre os galhos");
    }
}
