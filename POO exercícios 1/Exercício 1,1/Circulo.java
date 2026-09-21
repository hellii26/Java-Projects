public class Circulo {
    private double raio;

    public Circulo() {
        this.raio = 0.0;
    }

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * Math.pow(this.raio, 2);
    }

    public double calcularCircunferencia() {
        return 2 * Math.PI * this.raio;
    }
}