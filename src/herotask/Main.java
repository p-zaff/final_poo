package herotask;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Classe principal da Central de Missões de Super-Heróis
 */
public class Main {
    private static final ArvoreMissoes arvore = new ArvoreMissoes();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregarMissoesIniciais();

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    inserirNovaMissao();
                    break;
                case 2:
                    removerMissaoConcluida();
                    break;
                case 3:
                    listarTodasMissoes();
                    break;
                case 4:
                    exibirMissoesOrdenadas();
                    break;
                case 0:
                    System.out.println("\nEncerrando a Central de Missões. Até a próxima patrulha!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n==============================================================");
        System.out.println("       CENTRAL DE MISSÕES - LIGA DE SUPER-HERÓIS    ");
        System.out.println("==============================================================");
        System.out.println("1. Inserir nova missão");
        System.out.println("2. Remover missão concluída (por ID)");
        System.out.println("3. Listar todas as missões (Árvore Binária Em-Ordem)");
        System.out.println("4. Exibir missões ordenadas (Insertion Sort)");
        System.out.println("0. Sair");
        System.out.println("--------------------------------------------------------------");
    }

    private static void inserirNovaMissao() {
        System.out.println("\n--- Cadastrar Nova Missão ---");
        int id = lerInteiro("ID da missão (número inteiro): ");
        if (arvore.buscarPorId(id) != null) {
            System.out.println("Erro: já existe uma missão cadastrada com o ID " + id + ".");
            return;
        }

        String nome = lerTextoObrigatorio("Nome da missão: ");
        LocalDate dataEntrega = lerData("Data limite de entrega (dd/mm/aaaa): ");
        Prioridade prioridade = lerPrioridade("Prioridade (Alta, Média, Baixa): ");
        String heroi = lerTextoObrigatorio("Herói responsável: ");
        String cidade = lerTextoObrigatorio("Cidade / Local da ocorrência: ");

        Missao nova = new Missao(id, nome, dataEntrega, prioridade, heroi, cidade);
        arvore.inserir(nova);
        System.out.println("Missão cadastrada na Árvore Binária com sucesso!");
    }

    private static void removerMissaoConcluida() {
        System.out.println("\n--- Concluir / Remover Missão ---");
        if (arvore.estaVazia()) {
            System.out.println("Não há missões cadastradas.");
            return;
        }
        int id = lerInteiro("Informe o ID da missão concluída: ");
        Missao removida = arvore.removerPorId(id);
        if (removida != null) {
            System.out.println("Missão concluída e removida: " + removida.getNome());
        } else {
            System.out.println("Nenhuma missão encontrada com o ID " + id + ".");
        }
    }

    private static void listarTodasMissoes() {
        System.out.println("\n--- Missões na Árvore Binária (Hierarquia: Prioridade / Data) ---");
        if (arvore.estaVazia()) {
            System.out.println("Nenhuma missão cadastrada no momento.");
            return;
        }
        Missao[] missoes = arvore.paraVetorEmOrdem();
        imprimirTabela(missoes);
    }

    private static void exibirMissoesOrdenadas() {
        System.out.println("\n--- Exibir Missões Ordenadas (Insertion Sort) ---");
        if (arvore.estaVazia()) {
            System.out.println("Nenhuma missão cadastrada para ordenar.");
            return;
        }

        System.out.println("Escolha o critério de ordenação:");
        System.out.println("1. Por data de entrega");
        System.out.println("2. Por prioridade (Alta -> Média -> Baixa)");
        System.out.println("3. Por nome da missão (ordem alfabética)");
        int escolha = lerInteiro("Critério: ");

        OrdenadorInsertionSort.Criterio criterio;
        switch (escolha) {
            case 1:
                criterio = OrdenadorInsertionSort.Criterio.DATA_ENTREGA;
                break;
            case 2:
                criterio = OrdenadorInsertionSort.Criterio.PRIORIDADE;
                break;
            case 3:
                criterio = OrdenadorInsertionSort.Criterio.NOME;
                break;
            default:
                System.out.println("Critério inválido.");
                return;
        }

        Missao[] vetor = arvore.paraVetorEmOrdem();
        OrdenadorInsertionSort.ordenar(vetor, criterio);

        System.out.println("\nMissões ordenadas por: " + criterio.getDescricao());
        imprimirTabela(vetor);
    }

    private static void imprimirTabela(Missao[] missoes) {
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        for (Missao m : missoes) {
            System.out.println(m);
        }
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        System.out.println("Total de missões: " + missoes.length);
    }

    private static void carregarMissoesIniciais() {
        arvore.inserir(new Missao(101, "Impedir assalto do Duende Verde",
                Missao.parseData("15/12/2026"), Prioridade.ALTA, "Homem-Aranha", "Nova York"));
        arvore.inserir(new Missao(102, "Desarmar bomba no Porto",
                Missao.parseData("11/12/2026"), Prioridade.ALTA, "Batman", "Gotham City"));
        arvore.inserir(new Missao(103, "Patrulha orbital de satélites",
                Missao.parseData("20/12/2026"), Prioridade.BAIXA, "Lanterna Verde", "Órbita da Terra"));
        arvore.inserir(new Missao(104, "Escoltar comboio humanitário",
                Missao.parseData("13/12/2026"), Prioridade.MEDIA, "Mulher-Maravilha", "Metrópolis"));
    }

    private static int lerInteiro(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static String lerTextoObrigatorio(String prompt) {
        while (true) {
            System.out.print(prompt);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    private static LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(prompt);
            String texto = scanner.nextLine();
            try {
                return Missao.parseData(texto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Prioridade lerPrioridade(String prompt) {
        while (true) {
            System.out.print(prompt);
            String texto = scanner.nextLine();
            try {
                return Prioridade.fromTexto(texto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
