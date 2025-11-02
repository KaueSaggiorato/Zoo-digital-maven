package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

public abstract class Peixe extends Animal {
    private String tipoAgua; // Doce ou Salgada

    public Peixe(String nome, int idade, String tipoAgua) {
        super(nome, "Peixe", idade);
        this.tipoAgua = tipoAgua;
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        this.tipoAgua = tipoAgua;
    }

    public void soltarBolha() {
        System.out.println(getNome() + " está soltando bolhas");
    }
}
