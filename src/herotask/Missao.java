package herotask;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Representa uma tarefa/missão cadastrada na Central de Super-Heróis.
 */
public class Missao {
    public static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final int id;
    private String nome;
    private LocalDate dataEntrega;
    private Prioridade prioridade;
    private String heroiResponsavel;
    private String cidade;

    public Missao(int id, String nome, LocalDate dataEntrega, Prioridade prioridade,
                  String heroiResponsavel, String cidade) {
        this.id = id;
        this.nome = nome;
        this.dataEntrega = dataEntrega;
        this.prioridade = prioridade;
        this.heroiResponsavel = heroiResponsavel;
        this.cidade = cidade;
    }

    public static LocalDate parseData(String dataTexto) {
        try {
            return LocalDate.parse(dataTexto.trim(), FORMATO_DATA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Utilize o formato dd/mm/aaaa (ex: 25/12/2026).");
        }
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public String getDataEntregaFormatada() {
        return dataEntrega.format(FORMATO_DATA);
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public String getHeroiResponsavel() {
        return heroiResponsavel;
    }

    public String getCidade() {
        return cidade;
    }

    @Override
    public String toString() {
        return String.format("[ID: %03d] %-32s | Entrega: %s | Prioridade: %-5s | Herói: %-16s | Local: %s",
                id, nome, getDataEntregaFormatada(), prioridade.getDescricao(), heroiResponsavel, cidade);
    }
}
