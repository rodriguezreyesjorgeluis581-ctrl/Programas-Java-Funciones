import java.util.Scanner;

public class Funcion1 {

    // Función que calcula y devuelve el área de un círculo
    public static double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    // Función que calcula y devuelve el perímetro de un círculo
    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Área y perímetro de un círculo ===");
        System.out.print("Ingresa el radio del círculo: ");
        double radio = sc.nextDouble();

        if (radio <= 0) {
            System.out.println("Error: el radio debe ser mayor que 0.");
        } else {
            double area = calcularArea(radio);
            double perimetro = calcularPerimetro(radio);
            System.out.printf("Área: %.2f%n", area);
            System.out.printf("Perímetro: %.2f%n", perimetro);
        }
        sc.close();
    }
}
