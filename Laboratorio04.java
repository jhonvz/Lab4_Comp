import java.util.List;
import java.util.Scanner;

public class Laboratorio04 {
    public static void main(String[] args) {
        System.out.println("=== Analizador Léxico ===");
        
         Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el código a analizar: ");
        String codigo = scanner.nextLine();
        scanner.close();

        AnalizadorLexico analizador = new AnalizadorLexico(codigo);
        List<String> tokens = analizador.analizar();


        System.out.println("\nTokens generados:");
        for (String token : tokens) {
            System.out.println(token);
        }
    }
}
