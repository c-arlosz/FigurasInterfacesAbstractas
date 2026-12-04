public abstract class Figura {
    private String color;

    public Figura(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("el color no puede ser vacio ni nulo");
        }
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
}