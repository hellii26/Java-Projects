public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE RETANGULO ===\n");

        // 1. Instanciação com valores válidos
        System.out.println("1. Criar retângulo com base = 4.0 e altura = 3.0:");
        Retangulo r1 = new Retangulo(4.0, 3.0);

        // Exibição dos dados do objeto através do toString()
        System.out.println(r1.toString());

        // Teste dos métodos de cálculo e seletores
        System.out.println("Base (getBase): " + r1.getBase());
        System.out.println("Altura (getAltura): " + r1.getAltura());
        System.out.println("Área (calcArea): " + r1.calcArea());
        System.out.println("Diagonal (calcDiagonal): " + r1.calcDiagonal());

        System.out.println("\n-----------------------------------\n");

        // 2. Teste de modificação de atributos (setters)
        System.out.println("2. Alterar base para 5.0 e altura para 12.0:");
        r1.setBase(5.0);
        r1.setAltura(12.0);

        System.out.println(r1.toString());
        System.out.println("Nova Área: " + r1.calcArea());
        System.out.println("Nova Diagonal: " + r1.calcDiagonal());

        System.out.println("\n-----------------------------------\n");

        // 3. Teste de validação com valores inválidos (negativos ou zero)
        System.out.println("3. Tentar criar retângulo com valores inválidos (-2.0 e 0.0):");
        Retangulo r2 = new Retangulo(-2.0, 0.0);
        System.out.println(r2.toString());
    }
}