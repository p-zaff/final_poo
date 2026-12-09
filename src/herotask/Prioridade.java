package herotask;

/**
 * Representa os níveis de prioridade de uma missão de super-herói.
 */
public enum Prioridade {
    ALTA(1, "Alta"),
    MEDIA(2, "Média"),
    BAIXA(3, "Baixa");

    private final int nivelUrgencia;
    private final String descricao;

    Prioridade(int nivelUrgencia, String descricao) {
        this.nivelUrgencia = nivelUrgencia;
        this.descricao = descricao;
    }

    /**
     * Menor número indica maior urgência (1 = Alta, 2 = Média, 3 = Baixa).
     */
    public int getNivelUrgencia() {
        return nivelUrgencia;
    }

    public String getDescricao() {
        return descricao;
    }

    public static Prioridade fromTexto(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Prioridade não pode ser nula.");
        }
        String normalizado = texto.trim().toLowerCase()
                .replace("é", "e");
        switch (normalizado) {
            case "alta":
            case "1":
                return ALTA;
            case "media":
            case "2":
                return MEDIA;
            case "baixa":
            case "3":
                return BAIXA;
            default:
                throw new IllegalArgumentException("Prioridade inválida: '" + texto + "'. Use Alta, Média ou Baixa.");
        }
    }
}
