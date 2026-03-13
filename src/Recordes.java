import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Recordes {
    private final Map<String, Integer> recordes = new HashMap<>();
    private static final String ARQUIVO = "recorde_jogo.txt";
    
    public Recordes() {
        carregar();
    }
    
    public void atualizar(String dificuldade, int tentativas) {
        recordes.putIfAbsent(dificuldade, Integer.MAX_VALUE);
        if (tentativas < recordes.get(dificuldade)) {
            recordes.put(dificuldade, tentativas);
            System.out.println("\n🏆 NOVO RECORDE em " + dificuldade + ": " + tentativas + " tentativas!");
        }
    }
    
    public void mostrar() {
        System.out.println("\n🏆 RECORDES ATUAIS:");
        if (recordes.isEmpty()) {
            System.out.println("  Ainda sem recordes!");
        } else {
            recordes.forEach((diff, tent) -> 
                System.out.println("  " + diff + ": " + tent + " tentativas"));
        }
        Util.pausar(3000);
    }
    
    private void carregar() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(":");
                if (partes.length == 2) {
                    recordes.put(partes[0].trim(), Integer.parseInt(partes[1].trim()));
                }
            }
        } catch (IOException e) {
            // Sem arquivo ainda
        }
    }
    
    public void salvar() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO))) {
            recordes.forEach((diff, tent) -> writer.println(diff + ":" + tent));
        } catch (IOException e) {
            System.out.println("⚠️ Erro ao salvar recordes");
        }
    }
}