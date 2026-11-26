package utils;

public enum StatusReproducao {
    PRENHA((byte) 1, false),
    SECA((byte) 2, false),
    PARIDA((byte) 3, true);

    private byte ordem;
    private boolean finalizado;


    public static StatusReproducao fromIndex(int index) {
        return switch (index) {
            case 1 -> PRENHA;
            case 2 -> SECA;
            case 3 -> PARIDA;
            default -> PRENHA;
        };
    }

    private StatusReproducao(byte ordem, boolean finalizado) {
        this.ordem = ordem;
        this.finalizado = finalizado;
    }

    public byte getOrdem() {
        return this.ordem;
    }

    public boolean isFinalizado() {
        return this.finalizado;
    }
}
