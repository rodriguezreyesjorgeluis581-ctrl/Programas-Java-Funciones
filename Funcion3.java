import java.text.Normalizer;
import java.util.Scanner;

public class Funcion3 {

    // Función que determina si una cadena es un palíndromo.
    // Ignora mayúsculas, espacios, signos y acentos.
    public static boolean esPalindromo(String texto) {
        String limpio = Normalizer.normalize(texto.toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("[^a-z0-9]", "");

        int inicio = 0;
        int fin = limpio.length() - 1;
        while (inicio < fin) {
            if (limpio.charAt(inicio) != limpio.charAt(fin)) {
                return false;
            }
            inicio++;
            fin--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Palíndromo ===");
        System.out.print("Ingresa una cadena de texto: ");
        String cadena = sc.nextLine();

        if (esPalindromo(cadena)) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es un palíndromo");
        }
        sc.close();
    }
}
