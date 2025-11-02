package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

public abstract class Reptil extends Animal {
    private boolean venenoso;

    public Reptil(String nome, int idade, boolean venenoso) {
        super(nome, "Réptil", idade);
        this.venenoso = venenoso;
    }

    public boolean isVenenoso() {
        return venenoso;
    }

    public void setVenenoso(boolean venenoso) {
        this.venenoso = venenoso;
    }

    public void trocarPele() {
        System.out.println(getNome() + " está trocando de pele");
    }
}
