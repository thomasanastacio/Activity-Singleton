public class ControleVolume {
    private static final ControleVolume INSTANCE = new ControleVolume();
    private int volume;

    private ControleVolume() {
        volume = 50; // volume inicial
    }

    public static ControleVolume getInstance() {
        return INSTANCE;
    }

    public int getVolume() {
        return volume;
    }

    public void aumentar(int passo) {
        if (passo <= 0) {
            throw new IllegalArgumentException("Passo deve ser > 0");
        }
        volume = Math.min(volume + passo, 100);
    }

    public void diminuir(int passo) {
        if (passo <= 0) {
            throw new IllegalArgumentException("Passo deve ser > 0");
        }
        volume = Math.max(volume - passo, 0);
    }

    public void mutar() {
        volume = 0;
    }

    public void setVolume(int novoVolume) {
        if (novoVolume < 0 || novoVolume > 100) {
            throw new IllegalArgumentException("Volume deve estar entre 0 e 100");
        }
        volume = novoVolume;
    }
}