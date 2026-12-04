import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
    List<Dibujable> figuras = new ArrayList<>();
    figuras.add(new Circulo("azul",2));
    figuras.add(new Rectangulo("rojo",2,4));

    for(Dibujable recorrer: figuras) {
        recorrer.dibujar();
        Figura rec = (Figura) recorrer;
        System.out.println("Area: " + rec.calcularArea());
        System.out.println("Perimetro ; " + rec.calcularPerimetro());
    }
    }
}
