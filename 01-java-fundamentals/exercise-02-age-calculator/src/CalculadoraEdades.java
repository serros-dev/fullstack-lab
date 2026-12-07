
import java.util.Scanner;

public class CalculadoraEdades {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] edadesDentroDe = {-5, 5, 10, 20};
        int edad;
        String entrada;

        do {
            System.out.println("Inserte su edad:");
            entrada = scanner.next();

        } while (!entrada.matches("\\d+") ||  //Primera condición es para saber si es dígito
                Integer.parseInt(entrada) <= 0);

        edad = Integer.parseInt(entrada);

        for (int i = 0; i < edadesDentroDe.length; i++) {
            calcularEdad(edad, edadesDentroDe[i]);
        }

        scanner.close();
    }

    private static void calcularEdad(int edad, int diferenciaEdad) {

        if (diferenciaEdad < 0) {
            System.out.println("Hace " + (-diferenciaEdad) +
                    " años tenías " + (edad + diferenciaEdad) + " años");
        } else {
            System.out.println("Dentro de " + diferenciaEdad +
                    " años tendrás " + (edad + diferenciaEdad) + " años");
        }
    }
}
