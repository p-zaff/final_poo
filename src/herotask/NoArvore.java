package herotask;

/**
 * Nó da Árvore Binária de Busca que armazena uma Missao.
 */
public class NoArvore {
    Missao missao;
    NoArvore esquerda;
    NoArvore direita;

    public NoArvore(Missao missao) {
        this.missao = missao;
        this.esquerda = null;
        this.direita = null;
    }
}
