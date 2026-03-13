public enum Dificuldade {
    FACIL(1, 50, "🟢 FÁCIL"),
    MEDIO(2, 100, "🟡 MÉDIO"),
    DIFICIL(3, 1000, "🔴 DIFÍCIL");
    
    private final int numero;
    private final int maximo;
    private final String descricao;
    
    Dificuldade(int numero, int maximo, String descricao) {
        this.numero = numero;
        this.maximo = maximo;
        this.descricao = descricao;
    }
    
    public static Dificuldade fromNumero(int numero) {
        return switch (numero) {
            case 1 -> FACIL;
            case 2 -> MEDIO;
            case 3 -> DIFICIL;
            default -> null;
        };
    }
    
    public int getNumero() { return numero; }
    public int getMaximo() { return maximo; }
    public String getDescricao() { return descricao; }
}