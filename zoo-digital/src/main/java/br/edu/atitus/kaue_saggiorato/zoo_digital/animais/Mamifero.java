package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

public abstract class Mamifero extends Animal {
    private boolean temPelo;

    public Mamifero(String nome, int idade, boolean temPelo) {
        super(nome, "Mamífero", idade);
        this.temPelo = temPelo;
    }

    public boolean isTemPelo() {
        return temPelo;
    }

    public void setTemPelo(boolean temPelo) {
        this.temPelo = temPelo;
    }

    public void amamentar() {
        System.out.println(getNome() + " está amamentando seu filhote.");
    }
}
