import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Estatisticas estatisticas = new Estatisticas();
        Recordes recordes = new Recordes();
        
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        
        Util.limparTela();
        System.out.println(Util.COR_VERDE + "🎮 JOGO DE ADIVINHAÇÃO - ESTRUTURA PROFISSIONAL" + Util.COR_RESET);
        
        while (continuar) {
            Util.limparTela();
            Util.mostrarMenuPrincipal();
            
            int opcao = Util.lerInteiro("Escolha: ");
            
            switch (opcao) {
                case 1, 2, 3 -> {
                    Dificuldade dificuldade = Dificuldade.fromNumero(opcao);
                    Jogo jogo = new Jogo(dificuldade, estatisticas, recordes);
                    jogo.jogar();
                }
                case 4 -> estatisticas.mostrar();
                case 5 -> recordes.mostrar();
                case 6 -> continuar = false;
                default -> System.out.println(Util.COR_VERMELHO + "❌ Opção inválida!" + Util.COR_RESET);
            }
            
            if (continuar) {
                System.out.print(Util.COR_AMARELO + "\nContinuar? (Enter/Sair): " + Util.COR_RESET);
                scanner.nextLine();
            }
        }
        
        estatisticas.salvar();
        recordes.salvar();
        System.out.println(Util.COR_VERDE + "👋 Até logo!" + Util.COR_RESET);
        scanner.close();
    }
}