public class Rectangulo extends Figura implements Dibujable {
    private double base;
    private double altura;

    public Rectangulo(String color, double base, double altura) {
        super(color);
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException ("la base y la altura debe ser mayor a cero");
        }
        this.base = base;
        this.altura = altura;
    }
    @Override
    public double calcularArea() {
        return base * altura;
    }
    @Override
    public double calcularPerimetro() {
        return (2*base)+ (2*altura);
    }
    @Override
    public void dibujar() {
        System.out.println("dibujando un Rectangulo");
    }
}
