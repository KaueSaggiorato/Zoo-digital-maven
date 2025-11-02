package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

public abstract class Ave extends Animal {
    private String corPenas;

    public Ave(String nome, int idade, String corPenas) {
        super(nome, "Ave", idade);
        this.corPenas = corPenas;
    }

    public String getCorPenas() {
        return corPenas;
    }

    public void setCorPenas(String corPenas) {
        this.corPenas = corPenas;
    }

    public void bicar() {
        System.out.println(getNome() + " está bicando alimentos.");
    }
}
