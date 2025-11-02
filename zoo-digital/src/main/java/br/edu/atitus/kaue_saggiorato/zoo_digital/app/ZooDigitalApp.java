package br.edu.atitus.kaue_saggiorato.zoo_digital.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import br.edu.atitus.kaue_saggiorato.zoo_digital.animais.*;
import br.edu.atitus.kaue_saggiorato.zoo_digital.comportamentos.*;

public class ZooDigitalApp {

    private static List<Animal> listaAnimais = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== ZOO ATITUS ===");

        boolean running = true;
        while (running) {
            exibirMenu();
            int opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarAnimal();
                    break;
                case 2:
                    listarTodosAnimais();
                    break;
                case 3:
                    listarCorredores();
                    break;
                case 4:
                    listarNadadores();
                    break;
                case 5:
                    listarVoadores();
                    break;
                case 6:
                    listarPredadores();
                    break;
                case 7:
                    exibirTotalAnimais();
                    break;
                case 0:
                    System.out.println("Saindo do Zoo...");
                    running = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Cadastrar Animal");
        System.out.println("2 - Listar Todos Animais");
        System.out.println("3 - Listar Animais Corredores");
        System.out.println("4 - Listar Animais Nadadores");
        System.out.println("5 - Listar Animais Voadores");
        System.out.println("6 - Listar Animais Predadores");
        System.out.println("7 - Exibir Total de Animais");
        System.out.println("0 - Sair");
    }

    // ------------------- Opções do menu -------------------

    private static void cadastrarAnimal() {
        System.out.println("\nTipos de animais:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Golfinho");
        System.out.println("3 - Pato");
        System.out.println("4 - Pinguim");
        System.out.println("5 - Traira");
        System.out.println("6 - PeixeMorcego");
        System.out.println("7 - Cobra");
        System.out.println("8 - Lagarto");
        System.out.println("9 - Jacare");
        System.out.println("10 - Camaleao");

        int tipo = lerInt("Escolha o tipo de animal: ");
        String nome = lerString("Nome: ");
        int idade = lerInt("Idade: ");

        switch (tipo) {
            case 1:
                String raca = lerString("Raça: ");
                listaAnimais.add(new Cachorro(nome, idade, raca));
                break;
            case 2:
                listaAnimais.add(new Golfinho(nome, idade));
                break;
            case 3:
                String cor = lerString("Cor das penas: ");
                listaAnimais.add(new Pato(nome, idade, cor));
                break;
            case 4:
                cor = lerString("Cor das penas: ");
                listaAnimais.add(new Pinguim(nome, idade, cor));
                break;
            case 5:
                listaAnimais.add(new Traira(nome, idade));
                break;
            case 6:
                listaAnimais.add(new PeixeMorcego(nome, idade));
                break;
            case 7:
                listaAnimais.add(new Cobra(nome, idade, true));
                break;
            case 8:
                listaAnimais.add(new Lagarto(nome, idade, false));
                break;
            case 9:
                listaAnimais.add(new Jacare(nome, idade, false));
                break;
            case 10:
                listaAnimais.add(new Camaleao(nome, idade, false));
                break;
            default:
                System.out.println("Tipo inválido!");
                break;
        }

        System.out.println("Animal cadastrado com sucesso!");
    }

    private static void listarTodosAnimais() {
        System.out.println("\n--- Todos os Animais ---");
        for (Animal a : listaAnimais) {
            System.out.println(a.getEspecie() + " - " + a.getNome() + " (" + a.getIdade() + " anos)");
            a.emitirSom();
            a.comer();
        }
    }

    private static void listarCorredores() {
        System.out.println("\n--- Animais Corredores ---");
        for (Animal a : listaAnimais) {
            if (a instanceof Corredor) {
                Corredor corredor = (Corredor) a;
                System.out.println(a.getEspecie() + " - " + a.getNome());
                corredor.correr();
            }
        }
    }

    private static void listarNadadores() {
        System.out.println("\n--- Animais Nadadores ---");
        for (Animal a : listaAnimais) {
            if (a instanceof Nadador) {
                Nadador nadador = (Nadador) a;
                System.out.println(a.getEspecie() + " - " + a.getNome());
                nadador.nadar();
            }
        }
    }

    private static void listarVoadores() {
        System.out.println("\n--- Animais Voadores ---");
        for (Animal a : listaAnimais) {
            if (a instanceof Voador) {
                Voador voador = (Voador) a;
                System.out.println(a.getEspecie() + " - " + a.getNome());
                voador.voar();
            }
        }
    }

    private static void listarPredadores() {
        System.out.println("\n--- Animais Predadores ---");
        for (Animal a : listaAnimais) {
            if (a instanceof Predador) {
                Predador predador = (Predador) a;
                System.out.println(a.getEspecie() + " - " + a.getNome());
                predador.cacar();
            }
        }
    }

    private static void exibirTotalAnimais() {
        System.out.println("\nTotal de animais cadastrados: " + Animal.getContador());
    }

    // ------------------- Métodos auxiliares -------------------
    private static int lerInt(String msg) {
        System.out.print(msg);
        while (!scanner.hasNextInt()) {
            System.out.println("Digite um número válido!");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpar buffer
        return valor;
    }

    private static String lerString(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }
}
