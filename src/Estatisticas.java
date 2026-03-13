import java.io.*;
import java.util.Properties;

public class Estatisticas {
    private static final String ARQUIVO = "estatisticas.properties";
    private int totalJogos = 0;
    private int vitorias = 0;
    
    public Estatisticas() {
        carregar();
    }
    
    public void registrarVitoria() {
        vitorias++;
        totalJogos++;
    }
    
    public void registrarDerrota() {
        totalJogos++;
    }
    
    public void mostrar() {
        double winRate = totalJogos > 0 ? (double) vitorias / totalJogos * 100 : 0;
        System.out.println("\n📊 ESTATÍSTICAS:");
        System.out.printf("Total Jogos: %d | Vitórias: %d | Win Rate: %.1f%%\n", 
                         totalJogos, vitorias, winRate);
        Util.pausar(3000);
    }
    
    private void carregar() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(ARQUIVO)) {
            props.load(fis);
            totalJogos = Integer.parseInt(props.getProperty("totalJogos", "0"));
            vitorias = Integer.parseInt(props.getProperty("vitorias", "0"));
        } catch (Exception e) {
            // Primeira execução
        }
    }
    
    public void salvar() {
        Properties props = new Properties();
        props.setProperty("totalJogos", String.valueOf(totalJogos));
        props.setProperty("vitorias", String.valueOf(vitorias));
        try (FileOutputStream fos = new FileOutputStream(ARQUIVO)) {
            props.store(fos, "Estatísticas do Jogo");
        } catch (IOException e) {
            System.out.println("⚠️ Erro ao salvar estatísticas");
        }
    }
}