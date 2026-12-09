# Gerenciador de Missões — Liga de Super-Heróis

**Autor:** Pedro Boff
**Disciplina:** Estruturas de Dados e Algoritmos de Ordenação  

---

## Visão Geral
Aplicação em console desenvolvida em Java para o controle de missões de super-heróis. Cada registro armazena um identificador numérico, o título da missão, a data limite (`dd/mm/aaaa`), o nível de prioridade (`Alta`, `Média` ou `Baixa`), o herói designado e a cidade da ocorrência.

## Arquitetura do Projeto
O código foi organizado no pacote `herotask`, separando modelos, estrutura de dados, ordenação e interface com o usuário:

| Arquivo | Responsabilidade |
| :--- | :--- |
| `Main.java` | Menu interativo e leitura/validação de entradas |
| `Missao.java` | Modelo da tarefa e conversão de datas (`LocalDate`) |
| `Prioridade.java` | Enumeração dos níveis de prioridade |
| `NoArvore.java` | Estrutura do nó da árvore binária |
| `ArvoreMissoes.java` | Árvore Binária de Busca com inserção, busca e remoção |
| `OrdenadorInsertionSort.java` | Algoritmo Insertion Sort multi-critério |

## Decisões Técnicas

### Estrutura de Dados: Árvore Binária de Busca
Optou-se por uma **Árvore Binária de Busca (ABB)** para manter as missões organizadas hierarquicamente já no momento do cadastro. A chave de posicionamento considera primeiro a prioridade (colocando missões de prioridade `Alta` mais à esquerda no percurso em-ordem) e, em caso de empate, a data de entrega e o ID. A remoção de missões concluídas trata os três casos clássicos da ABB (nó folha, um filho e dois filhos com sucessor em-ordem).

### Algoritmo de Ordenação: Insertion Sort
Para exibir as missões sob diferentes perspectivas (por data de entrega, por prioridade ou por ordem alfabética do nome), os nós são extraídos via percurso em-ordem e ordenados pelo **Insertion Sort**. Trata-se de um método estável, de implementação direta e eficiente para listas de tamanho moderado ou parcialmente ordenadas ($O(n)$ no melhor caso e $O(n^2)$ no pior caso).

## Execução
Dentro da pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/herotask/*.java
java -cp out herotask.Main
```

### Exemplo de Saída
```text
==============================================================
       CENTRAL DE MISSÕES - LIGA DE SUPER-HERÓIS  
==============================================================
1. Inserir nova missão
2. Remover missão concluída (por ID)
3. Listar todas as missões (Árvore Binária Em-Ordem)
4. Exibir missões ordenadas (Insertion Sort)
0. Sair
--------------------------------------------------------------
Escolha uma opção: 3

--- Missões na Árvore Binária (Hierarquia: Prioridade / Data) ---
----------------------------------------------------------------------------------------------------------------
[ID: 102] Desarmar bomba no Porto          | Entrega: 11/12/2026 | Prioridade: Alta  | Herói: Batman           | Local: Gotham City
[ID: 101] Impedir assalto do Duende Verde  | Entrega: 15/12/2026 | Prioridade: Alta  | Herói: Homem-Aranha     | Local: Nova York
[ID: 104] Escoltar comboio humanitário     | Entrega: 13/12/2026 | Prioridade: Média | Herói: Mulher-Maravilha | Local: Metrópolis
[ID: 103] Patrulha orbital de satélites    | Entrega: 20/12/2026 | Prioridade: Baixa | Herói: Lanterna Verde   | Local: Órbita da Terra
----------------------------------------------------------------------------------------------------------------
Total de missões: 4
```
