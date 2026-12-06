import java.util.Scanner;

public class Funcion2 {

    // Función que devuelve true si la persona puede votar (18 años o más)
    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Verificar edad para votar ===");
        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();

        if (edad < 0) {
            System.out.println("Edad no válida.");
        } else {
            boolean resultado = puedeVotar(edad);
            System.out.println("¿Puede votar? " + resultado);
            if (resultado) {
                System.out.println("La persona es elegible para votar.");
            } else {
                System.out.println("La persona no es elegible para votar.");
            }
        }
        sc.close();
    }
}
