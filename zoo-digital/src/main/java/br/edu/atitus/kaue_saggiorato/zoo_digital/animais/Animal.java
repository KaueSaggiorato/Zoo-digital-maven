package br.edu.atitus.kaue_saggiorato.zoo_digital.animais;

public abstract class Animal {
    private String nome;
    private String especie;
    private int idade;
    private static int contador = 0;

    public Animal(String nome, String especie, int idade) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        contador++;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public int getIdade() {
        return idade;
    }

    public static int getContador() {
        return contador;
    }

    public abstract void emitirSom();
    public abstract void comer();
}
