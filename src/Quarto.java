public class Quarto {

    private int numero;
    private String tipo;
    private double diaria;
    private boolean ocupado;

    public Quarto (int numero, String tipo, double diaria) {

        this.numero = numero;
        this.tipo = tipo;
        this.diaria = diaria;
        this.ocupado = false;
    }

    public int getNumero() {

        return numero;
    }

    public void setNumero(int numero) {

        this.numero = numero;
    }

    public String getTipo() {

        return tipo;
    }

    public void setTipo(String tipo) {

        this.tipo = tipo;
    }

    public double getDiaria() {

        return diaria;
    }

    public void setDiaria(double diaria) {

        this.diaria = diaria;
    }

    public boolean isOcupado() {

        return ocupado;
    }

    public void setOcupado(boolean ocupado) {

        this.ocupado = ocupado;
    }

    public void reservaQuarto() {

        this.ocupado = true;
    }

    public void liberarQuarto() {

        this.ocupado = false;
    }

    @Override
    public String toString() {

        return "\n Numero: " + numero + "\n Tipo: " + tipo + "\n Diaria: " + diaria + "\n Ocupado: " + ocupado;
    }
}
