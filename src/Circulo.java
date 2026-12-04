public class Circulo extends Figura implements Dibujable {
    private double radio;

    public Circulo(String color, double radio) {
        super(color);
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser mayor a cero");
        }
        this.radio = radio;
    }
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }
    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
    @Override
    public void dibujar() {
        System.out.println("dibujando un circulo");
    }
}
