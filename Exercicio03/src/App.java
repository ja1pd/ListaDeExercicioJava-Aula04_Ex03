// Nome:Joào Pedro Bastos Neves
// Matrícula: 1261948367
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double valor;

        System.out.print("Digite o valor em Dólar: ");
        valor = entrada.nextDouble();

        System.out.println("Valor em reais: " + (valor * 4.95));

        entrada.close();
    }
    
}