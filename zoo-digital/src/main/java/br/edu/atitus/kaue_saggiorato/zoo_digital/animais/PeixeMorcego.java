package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

public class PeixeMorcego extends Peixe {

    public PeixeMorcego(String nome, int idade) {
        super(nome, idade, "Salgada"); // tipo de água
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está borbulhando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo pequenas algas");
    }
}
