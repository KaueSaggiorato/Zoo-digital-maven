package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.Predador;

public class Cobra extends Reptil implements Predador, Nadador, Corredor {

    public Cobra(String nome, int idade, boolean venenoso) {
        super(nome, idade, venenoso);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está assobiando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está engolindo sua presa");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando camundongos");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está se arrastando rapidamente");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando pelo rio");
    }
}
