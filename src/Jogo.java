import java.util.Random;
import java.util.Scanner;

public class Jogo {
    private static final int VIDAS_INICIAIS = 5;
    private final Dificuldade dificuldade;
    private final Estatisticas estatisticas;
    private final Recordes recordes;
    
    public Jogo(Dificuldade dificuldade, Estatisticas estatisticas, Recordes recordes) {
        this.dificuldade = dificuldade;
        this.estatisticas = estatisticas;
        this.recordes = recordes;
    }
    
    public void jogar() {
        Random random = new Random();
        int numeroSecreto = random.nextInt(dificuldade.getMaximo()) + 1;
        int vidas = VIDAS_INICIAIS;
        int tentativas = 0;
        boolean venceu = false;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(Util.COR_AMARELO + "\n🎯 " + dificuldade.getDescricao() + 
                          " (1-" + dificuldade.getMaximo() + ")" + Util.COR_RESET);
        System.out.println(Util.COR_VERMELHO + "❤️ Vidas iniciais: " + VIDAS_INICIAIS + Util.COR_RESET);
        
        while (vidas > 0 && !venceu) {
            Util.atualizarVidasETempo(vidas);
            
            System.out.print(Util.COR_CIANO + "Palpite " + (tentativas + 1) + ": " + Util.COR_RESET);
            int palpite = Util.lerInteiroPositivo(scanner);
            
            tentativas++;
            
            if (palpite == numeroSecreto) {
                venceu = true;
                estatisticas.registrarVitoria();
                recordes.atualizar(dificuldade.getDescricao(), tentativas);
                Util.mostrarVitoria(tentativas);
                Util.tocarSomVitoria();
            } else if (palpite < numeroSecreto) {
                System.out.println(Util.COR_VERDE + "📈 BAIXO!" + Util.COR_RESET);
                vidas--;
            } else {
                System.out.println(Util.COR_VERMELHO + "📉 ALTO!" + Util.COR_RESET);
                vidas--;
            }
            
            Util.pausar(1000);
        }
        
        if (!venceu) {
            estatisticas.registrarDerrota();
            System.out.println(Util.COR_VERMELHO + "\n💀 GAME OVER! Número: " + numeroSecreto + Util.COR_RESET);
            Util.tocarSomDerrota();
        }
        
        Util.pausar(3000);
    }
}