import java.util.Scanner;

public class BatalhaNaval {
    private static char[][] tabuleiroJogador1 = new char[8][8];
    private static char[][] tabuleiroJogador2 = new char[8][8];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarTabuleiros();
        posicionarArmas();
        jogar();
    }

    private static void inicializarTabuleiros() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                tabuleiroJogador1[i][j] = '-';
                tabuleiroJogador2[i][j] = '-';
            }
        }
    }

    private static void posicionarArmas() {
        System.out.println("Jogador 1, posicione suas armas:");
        posicionarArma(tabuleiroJogador1);
        System.out.println("Jogador 2, posicione suas armas:");
        posicionarArma(tabuleiroJogador2);
    }

    private static void posicionarArma(char[][] tabuleiro) {
        System.out.println("Submarinos (3):");
        for (int i = 0; i < 3; i++) {
            pedirPosicao(tabuleiro, 's');
        }
        System.out.println("Cruzadores (2):");
        for (int i = 0; i < 2; i++) {
            pedirPosicao(tabuleiro, 'c');
        }
        System.out.println("Porta-aviões (1):");
        pedirPosicao(tabuleiro, 'p');
    }

    private static void pedirPosicao(char[][] tabuleiro, char arma) {
        System.out.print("Digite linha (0-7) e coluna (0-7): ");
        int linha = scanner.nextInt();
        int coluna = scanner.nextInt();
        if (tabuleiro[linha][coluna] == '-') {
            tabuleiro[linha][coluna] = arma;
        } else {
            System.out.println("Posição ocupada, tente novamente.");
            pedirPosicao(tabuleiro, arma);
        }
    }

    private static void jogar() {
        boolean vezJogador1 = true;
        while (true) {
            if (vezJogador1) {
                System.out.println("Vez do Jogador 1");
                atirar(tabuleiroJogador2);
                vezJogador1 = false;
            } else {
                System.out.println("Vez do Jogador 2");
                atirar(tabuleiroJogador1);
                vezJogador1 = true;
            }
        }
    }

    private static void atirar(char[][] tabuleiro) {
        for (int i = 0; i < 2; i++) {
            System.out.print("Digite linha (0-7) e coluna (0-7): ");
            int linha = scanner.nextInt();
            int coluna = scanner.nextInt();
            if (tabuleiro[linha][coluna] != '-') {
                System.out.println("Acertou uma arma!");
                tabuleiro[linha][coluna] = 'X';
            } else {
                System.out.println("Água!");
                tabuleiro[linha][coluna] = 'O';
            }
        }
    }
}
