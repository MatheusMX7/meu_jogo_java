import java.util.Scanner;

public class Util {
    public static final String COR_RESET = "\u001B[0m";
    public static final String COR_VERDE = "\u001B[32m";
    public static final String COR_VERMELHO = "\u001B[31m";
    public static final String COR_AMARELO = "\u001B[33m";
    public static final String COR_CIANO = "\u001B[36m";
    public static final String COR_ROXO = "\u001B[35m";
    
    public static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    public static void mostrarMenuPrincipal() {
        System.out.println(COR_CIANO + "=".repeat(50) + COR_RESET);
        System.out.println(COR_AMARELO + "         JOGO PROFISSIONAL - MULTI-ARQUIVO" + COR_RESET);
        System.out.println(COR_CIANO + "=".repeat(50) + COR_RESET);
        System.out.println("1. 🟢 FÁCIL  2. 🟡 MÉDIO  3. 🔴 DIFÍCIL");
        System.out.println("4. 📊 STATS  5. 🏆 RECORDES  6. Sair");
        System.out.println(COR_CIANO + "=".repeat(50) + COR_RESET);
    }
    
    public static int lerInteiro(String prompt) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(COR_VERMELHO + "❌ Digite um número!" + COR_RESET);
            }
        }
    }
    
    public static int lerInteiroPositivo(Scanner scanner) {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor > 0) return valor;
                System.out.println(COR_VERMELHO + "❌ Número positivo!" + COR_RESET);
            } catch (NumberFormatException e) {
                System.out.println(COR_VERMELHO + "❌ Apenas números!" + COR_RESET);
            }
        }
    }
    
    public static void mostrarVitoria(int tentativas) {
        System.out.println(COR_VERDE + "\n🎉 PARABÉNS! Vitória em " + tentativas + " tentativas!" + COR_RESET);
    }
    
    public static void atualizarVidasETempo(int vidas) {
        System.out.print("\r" + COR_VERMELHO + "❤️ Vidas: " + vidas + COR_RESET);
    }
    
    public static void pausar(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void tocarSomVitoria() {
        System.out.print("\007\007\007");
        System.out.flush();
    }
    
    public static void tocarSomDerrota() {
        System.out.print("\007");
        System.out.flush();
    }
}