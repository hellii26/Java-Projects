import java.util.Locale;
import java.util.Scanner;

public class TestaCirculo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" === Teste da Classe === ");
        System.out.print("Informe o raio do circulo: ");
        double raioInput = scanner.nextDouble();

        Circulo c1 = new Circulo(raioInput);

        System.out.println("\n--- Resultados ---\n");
        System.out.printf("Raio informado: %.2f%n", c1.getRaio());
        System.out.printf("Área do círculo: %.2f%n", c1.calcularArea());
        System.out.printf("Circunferência: %.2f%n", c1.calcularCircunferencia());

        scanner.close();
    }
}