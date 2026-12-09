package herotask;

/**
 * Implementação manual do algoritmo Insertion Sort para ordenar missões.
 */
public class OrdenadorInsertionSort {

    public enum Criterio {
        DATA_ENTREGA("Data de Entrega"),
        PRIORIDADE("Prioridade"),
        NOME("Nome da Missão (Alfabética)");

        private final String descricao;

        Criterio(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    public static void ordenar(Missao[] vetor, Criterio criterio) {
        if (vetor == null || vetor.length <= 1) {
            return;
        }
        for (int i = 1; i < vetor.length; i++) {
            Missao chave = vetor[i];
            int j = i - 1;

            while (j >= 0 && comparar(vetor[j], chave, criterio) > 0) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = chave;
        }
    }

    private static int comparar(Missao a, Missao b, Criterio criterio) {
        int resultado;
        switch (criterio) {
            case DATA_ENTREGA:
                resultado = a.getDataEntrega().compareTo(b.getDataEntrega());
                break;
            case PRIORIDADE:
                resultado = Integer.compare(
                        a.getPrioridade().getNivelUrgencia(),
                        b.getPrioridade().getNivelUrgencia()
                );
                if (resultado == 0) {
                    resultado = a.getDataEntrega().compareTo(b.getDataEntrega());
                }
                break;
            case NOME:
                resultado = a.getNome().compareToIgnoreCase(b.getNome());
                break;
            default:
                resultado = 0;
        }
        if (resultado == 0) {
            return Integer.compare(a.getId(), b.getId());
        }
        return resultado;
    }
}
