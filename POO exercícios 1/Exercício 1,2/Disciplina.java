public class Disciplina {
    private String nome;
    private double notaBimestre1;
    private double notaBimestre2;
    private double notaProvaFinal;

    public Disciplina(String nome, double notaBimestre1, double notaBimestre2) {
        this.nome = nome;
        this.notaBimestre1 = notaBimestre1;
        this.notaBimestre2 = notaBimestre2;
        this.notaProvaFinal = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNotaBimestre1() {
        return notaBimestre1;
    }

    public void setNotaBimestre1(double notaBimestre1) {
        this.notaBimestre1 = notaBimestre1;
    }

    public double getNotaBimestre2() {
        return notaBimestre2;
    }

    public void setNotaBimestre2(double notaBimestre2) {
        this.notaBimestre2 = notaBimestre2;
    }

    public double getNotaProvaFinal() {
        return notaProvaFinal;
    }

    public void setNotaProvaFinal(double notaProvaFinal) {
        this.notaProvaFinal = notaProvaFinal;
    }

    public double calcularMediaParcial() {
        return (this.notaBimestre1 * 2 + this.notaBimestre2 * 3) / 5.0;
    }

    public boolean isAprovadoPorMedia() {
        return calcularMediaParcial() >= 60.0;
    }

    public double calcularMediaFinal() {
        if (isAprovadoPorMedia()) {
            return calcularMediaParcial();
        } else {
            return (calcularMediaParcial() + this.notaProvaFinal) / 2.0;
        }
    }

    public boolean isAprovadoFinal() {
        return calcularMediaFinal() >= 60.0;
    }
}