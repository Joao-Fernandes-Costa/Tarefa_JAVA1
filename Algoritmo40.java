import java.util.Scanner;

public class Algoritmo40 {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        // Declaração de variáveis
        int dividendo, divisor, quociente, resto;
        
        // Solicita e lê o dividendo
        System.out.print("Entre com o dividendo: ");
        dividendo = scanner.nextInt();
        
        // Solicita e lê o divisor
        System.out.print("Entre com o divisor: ");
        divisor = scanner.nextInt();
        
        // Calcula o quociente e o resto
        // O operador / em Java para inteiros dá o quociente
        quociente = dividendo / divisor;
        // O operador % (módulo) em Java dá o resto
        resto = dividendo % divisor;
        
        // Imprime os resultados
        System.out.println("\nDividendo: " + dividendo);
        System.out.println("Divisor:   " + divisor);
        System.out.println("Quociente: " + quociente);
        System.out.println("Resto:     " + resto);
        
        // Fecha o scanner
        scanner.close();
    }
}