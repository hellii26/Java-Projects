public class Retangulo {
    private double b; // base
    private double h; // altura

    // Construtor que recebe os valores iniciais da base e altura
    public Retangulo(double b, double h) {
        setBase(b);
        setAltura(h);
    }

    // Modificador da base com validação para valor positivo
    public void setBase(double b) {
        if (b > 0) {
            this.b = b;
        } else {
            System.out.println("Erro: A base deve ser um valor positivo! Valor mantido ou atribuído 1.0 por defeito.");
            if (this.b <= 0) {
                this.b = 1.0;
            }
        }
    }

    // Modificador da altura com validação para valor positivo
    public void setAltura(double h) {
        if (h > 0) {
            this.h = h;
        } else {
            System.out.println("Erro: A altura deve ser um valor positivo! Valor mantido ou atribuído 1.0 por defeito.");
            if (this.h <= 0) {
                this.h = 1.0;
            }
        }
    }

    // Retorna o valor da base
    public double getBase() {
        return b;
    }

    // Retorna o valor da altura
    public double getAltura() {
        return h;
    }

    // Calcula e retorna a área do retângulo (b * h)
    public double calcArea() {
        return b * h;
    }

    // Calcula e retorna a diagonal do retângulo sqrt(b² + h²)
    public double calcDiagonal() {
        return Math.sqrt(b * b + h * h);
    }

    // Retorna uma representação em texto dos atributos do objeto
    @Override
    public String toString() {
        return "Retângulo [base (b) = " + b + ", altura (h) = " + h + "]";
    }
}