import java.util.Locale;
import java.util.Scanner;

public class TestaDisciplina {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Notas Disciplina ===");
        System.out.print("Informe o nome da Disciplina: >_");
        String nomeDisciplina = scanner.nextLine();

        System.out.print("Informe a nota do 1º Bimestre: >_");
        double n1 = scanner.nextDouble();

        System.out.print("Informe a nota do 2º Bimestre: >_");
        double n2 = scanner.nextDouble();

        Disciplina disciplina = new Disciplina(nomeDisciplina, n1, n2);

        double mediaParcial = disciplina.calcularMediaParcial();
        System.out.printf("\nMédia Parcial: %.2f \n", mediaParcial);

        if (disciplina.isAprovadoPorMedia()) {
            System.out.println("\n --- Situação: Aprovado por média! --- ");
        } else {
            System.out.println("\n --- Situação: Para a prova final. --- ");
            System.out.print("Informe a nota da Prova Final: >_");
            double notaPF = scanner.nextDouble();

            disciplina.setNotaProvaFinal(notaPF);

            double mediaFinal = disciplina.calcularMediaFinal();
            System.out.printf("\n --- Média Final %.2f\n", mediaFinal);

            if (disciplina.isAprovadoFinal()) {
                System.out.println("\n --- Situação: Aprovado na prova final! --- ");
            } else {
                System.out.println("\n --- Situação: Repvorado. --- ");
            }
        }

        scanner.close();
    }
}