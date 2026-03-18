public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste 1: Mesma instância? ===");
        ControleVolume a = ControleVolume.getInstance();
        ControleVolume b = ControleVolume.getInstance();
        System.out.println("Mesma instância? " + (a == b));

        System.out.println("\n=== 2° Teste : Botão físico e player ===");
        BotaoFisicoVolume botao = new BotaoFisicoVolume();
        PlayerMusica player = new PlayerMusica();
        Alarme alarme = new Alarme();

        player.mostrarVolume();

        botao.pressionarMais();
        botao.pressionarMais();
        player.mostrarVolume();

        System.out.println("\n=== Teste 3: Alarme força volume ===");
        alarme.tocar();
        player.mostrarVolume();

        System.out.println("\n=== Teste 4: Mute e limites ===");
        ControleVolume.getInstance().mutar();
        player.mostrarVolume();

        ControleVolume.getInstance().setVolume(95);
        botao.pressionarMais();
        botao.pressionarMais();
        player.mostrarVolume();
    }
}

