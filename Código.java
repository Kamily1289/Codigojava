public class Jogador {
    private String nome;
    private char[][] meuJogo;    // Tabuleiro do jogador (8x8)
    private char[][] jogoDoAdversario; // Tabuleiro do adversário (8x8)

    public Jogador(String nome) {
        this.nome = nome;
        this.meuJogo = new char[8][8];
        this.jogoDoAdversario = new char[8][8];
        inicializarTabuleiro(meuJogo);
        inicializarTabuleiro(jogoDoAdversario);
    }

    private void inicializarTabuleiro(char[][] tabuleiro) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                tabuleiro[i][j] = '-'; // Inicializa com água
            }
        }
    }

    public void posicionarArmas(int tipo, int linha, int coluna) {
        char arma = (tipo == 0) ? 's' : (tipo == 1) ? 'c' : 'p';
        meuJogo[linha][coluna] = arma;
    }

    public boolean atirar(int linha, int coluna, Jogador adversario) {
        if (adversario.meuJogo[linha][coluna] != '-') {
            jogoDoAdversario[linha][coluna] = 'X'; // Acertou
            return true;
        } else {
            jogoDoAdversario[linha][coluna] = 'O'; // Errou
            return false;
        }
    }

    public void exibirTabuleiro(char[][] tabuleiro) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(tabuleiro[i][j] + " ");
            }
            System.out.println();
        }
    }
                             }
