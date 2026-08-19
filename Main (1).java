import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== PEDRA, PAPEL E TESOURA ===");
        System.out.println("1 - Pedra");
        System.out.println("2 - Papel");
        System.out.println("3 - Tesoura");

        System.out.print("Escolha uma opção: ");
        int jogador = entrada.nextInt();

        // Computador escolhe um número de 1 a 3
        int computador = random.nextInt(3) + 1;

        String nomeJogador = "";
        String nomeComputador = "";

        // Converte o número para o nome da escolha
        if (jogador == 1) {
            nomeJogador = "Pedra";
        } else if (jogador == 2) {
            nomeJogador = "Papel";
        } else if (jogador == 3) {
            nomeJogador = "Tesoura";
        } else {
            System.out.println("Opção inválida!");
            entrada.close();
            return;
        }

        if (computador == 1) {
            nomeComputador = "Pedra";
        } else if (computador == 2) {
            nomeComputador = "Papel";
        } else {
            nomeComputador = "Tesoura";
        }

        System.out.println("\nVocê escolheu: " + nomeJogador);
        System.out.println("Computador escolheu: " + nomeComputador);

        // Verifica quem ganhou
        if (jogador == computador) {
            System.out.println("🤝 Empate!");

        } else if (
            (jogador == 1 && computador == 3) ||
            (jogador == 2 && computador == 1) ||
            (jogador == 3 && computador == 2)
        ) {
            System.out.println("🎉 Você ganhou!");

        } else {
            System.out.println("💻 O computador ganhou!");
        }

        entrada.close();
    }
}