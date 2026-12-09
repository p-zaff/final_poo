package herotask;

/**
 * Árvore Binária de Busca (ABB) implementada manualmente para organizar
 * as missões de super-heróis hierarquicamente por prioridade e data de entrega.
 */
public class ArvoreMissoes {
    private NoArvore raiz;
    private int tamanho;

    public ArvoreMissoes() {
        this.raiz = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int getTamanho() {
        return tamanho;
    }

    /**
     * Insere uma nova missão na árvore binária.
     * Retorna false se já existir uma missão com o mesmo ID.
     */
    public boolean inserir(Missao novaMissao) {
        if (buscarPorId(novaMissao.getId()) != null) {
            return false;
        }
        raiz = inserirRecursivo(raiz, novaMissao);
        tamanho++;
        return true;
    }

    private NoArvore inserirRecursivo(NoArvore atual, Missao novaMissao) {
        if (atual == null) {
            return new NoArvore(novaMissao);
        }
        if (compararChaveHierarquica(novaMissao, atual.missao) < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, novaMissao);
        } else {
            atual.direita = inserirRecursivo(atual.direita, novaMissao);
        }
        return atual;
    }

    public Missao buscarPorId(int id) {
        return buscarPorIdRecursivo(raiz, id);
    }

    private Missao buscarPorIdRecursivo(NoArvore atual, int id) {
        if (atual == null) {
            return null;
        }
        if (atual.missao.getId() == id) {
            return atual.missao;
        }
        Missao naEsquerda = buscarPorIdRecursivo(atual.esquerda, id);
        if (naEsquerda != null) {
            return naEsquerda;
        }
        return buscarPorIdRecursivo(atual.direita, id);
    }

    /**
     * Remove uma missão concluída da árvore pelo seu ID.
     * Retorna a missão removida ou null caso o ID não seja encontrado.
     */
    public Missao removerPorId(int id) {
        Missao alvo = buscarPorId(id);
        if (alvo == null) {
            return null;
        }
        raiz = removerRecursivo(raiz, alvo);
        tamanho--;
        return alvo;
    }

    private NoArvore removerRecursivo(NoArvore atual, Missao alvo) {
        if (atual == null) {
            return null;
        }
        int cmp = compararChaveHierarquica(alvo, atual.missao);
        if (cmp < 0) {
            atual.esquerda = removerRecursivo(atual.esquerda, alvo);
        } else if (cmp > 0) {
            atual.direita = removerRecursivo(atual.direita, alvo);
        } else {
            if (atual.esquerda == null) {
                return atual.direita;
            }
            if (atual.direita == null) {
                return atual.esquerda;
            }
            NoArvore sucessor = encontrarMenor(atual.direita);
            atual.missao = sucessor.missao;
            atual.direita = removerRecursivo(atual.direita, sucessor.missao);
        }
        return atual;
    }

    private NoArvore encontrarMenor(NoArvore no) {
        NoArvore atual = no;
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual;
    }

    private int compararChaveHierarquica(Missao a, Missao b) {
        int cmpPrioridade = Integer.compare(
                a.getPrioridade().getNivelUrgencia(),
                b.getPrioridade().getNivelUrgencia()
        );
        if (cmpPrioridade != 0) {
            return cmpPrioridade;
        }
        int cmpData = a.getDataEntrega().compareTo(b.getDataEntrega());
        if (cmpData != 0) {
            return cmpData;
        }
        return Integer.compare(a.getId(), b.getId());
    }

    /**
     * Converte os elementos da árvore (percurso Em-Ordem) em um vetor.
     */
    public Missao[] paraVetorEmOrdem() {
        Missao[] vetor = new Missao[tamanho];
        int[] indice = {0};
        preencherEmOrdem(raiz, vetor, indice);
        return vetor;
    }

    private void preencherEmOrdem(NoArvore atual, Missao[] vetor, int[] indice) {
        if (atual == null) {
            return;
        }
        preencherEmOrdem(atual.esquerda, vetor, indice);
        vetor[indice[0]++] = atual.missao;
        preencherEmOrdem(atual.direita, vetor, indice);
    }
}
