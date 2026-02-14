import java.util.Scanner;

public class BatalhaNaval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criação dos jogadores
        System.out.println("Nome do Jogador 1:");
        Jogador jogador1 = new Jogador(sc.nextLine());
        System.out.println("Nome do Jogador 2:");
        Jogador jogador2 = new Jogador(sc.nextLine());

        // Posicionamento das armas (exemplo manual)
        jogador1.posicionarArmas(0, 1, 2); // Submarino
        jogador1.posicionarArmas(1, 3, 4); // Cruzador
        jogador1.posicionarArmas(2, 5, 6); // Porta-aviões

        jogador2.posicionarArmas(0, 2, 3);
        jogador2.posicionarArmas(1, 4, 5);
        jogador2.posicionarArmas(2, 6, 7);

        // Rodada de tiros
        for (int i = 0; i < 2; i++) {
            System.out.println("Jogador 1, informe seu tiro " + (i + 1));
            int linha = sc.nextInt();
            int coluna = sc.nextInt();
            jogador1.atirar(linha, coluna, jogador2);

            System.out.println("Jogador 2, informe seu tiro " + (i + 1));
            linha = sc.nextInt();
            coluna = sc.nextInt();
            jogador2.atirar(linha, coluna, jogador1);
        }

        // Exibir tabuleiros
        jogador1.exibirTabuleiro(jogador1.jogoDoAdversario);
        jogador2.exibirTabuleiro(jogador2.jogoDoAdversario);
    }
}
