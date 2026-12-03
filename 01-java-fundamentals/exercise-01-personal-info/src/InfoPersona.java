
import java.util.Scanner;

public class InfoPersona {

    static Scanner sc = new Scanner(System.in);

    static String nombre;
    static int edad;
    static String ciudadResidencia;
    static int altura;
    static boolean experienciaProgramacion;
    static String lenguajeFavorito;

    public static void main(String[] args) {

        solicitarDatos();
        mostrarDatos();

        sc.close();
    }

    private static void mostrarDatos() {

        System.out.println("\n========== CANDIDATO ==========");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Ciudad de residencia: " + ciudadResidencia);
        System.out.println("Altura: " + altura + " cm");
        System.out.println("Experiencia en programación: " +
                (experienciaProgramacion ? "Sí" : "No"));
        System.out.println("Lenguaje favorito: " + lenguajeFavorito);
        System.out.println("===============================");
    }

    static void solicitarDatos() {

        // NOMBRE
        do {
            System.out.println("Introduce tu nombre:");
            nombre = sc.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
            }

        } while (nombre.isEmpty());


        // EDAD
        do {
            System.out.println("Introduce tu edad:");

            while (!sc.hasNextInt()) {
                System.out.println("Debes introducir un número entero.");
                sc.nextLine();
            }

            edad = sc.nextInt();
            sc.nextLine();

            if (edad <= 0) {
                System.out.println("La edad debe ser mayor que cero.");
            }

        } while (edad <= 0);


        // CIUDAD
        do {
            System.out.println("Introduce tu ciudad de residencia:");
            ciudadResidencia = sc.nextLine().trim();

            if (ciudadResidencia.isEmpty()) {
                System.out.println("La ciudad no puede estar vacía.");
            }

        } while (ciudadResidencia.isEmpty());


        // ALTURA
        do {
            System.out.println("Introduce tu altura en cm:");

            while (!sc.hasNextInt()) {
                System.out.println("Debes introducir un número entero.");
                sc.nextLine();
            }

            altura = sc.nextInt();
            sc.nextLine();

            if (altura <= 0) {
                System.out.println("La altura debe ser mayor que cero.");
            }

        } while (altura <= 0);


        // EXPERIENCIA EN PROGRAMACIÓN
        String respuesta;

        do {
            System.out.println("¿Tienes experiencia programando (true/false)?");
            respuesta = sc.nextLine().trim();

            if (!respuesta.equalsIgnoreCase("true") &&
                    !respuesta.equalsIgnoreCase("false")) {
                System.out.println("Debes introducir true o false.");
            }

        } while (!respuesta.equalsIgnoreCase("true") &&
                !respuesta.equalsIgnoreCase("false"));

        experienciaProgramacion = Boolean.parseBoolean(respuesta);


        // LENGUAJE FAVORITO
        do {
            System.out.println("Introduce tu lenguaje de programación favorito:");
            lenguajeFavorito = sc.nextLine().trim();

            if (lenguajeFavorito.isEmpty()) {
                System.out.println("El lenguaje no puede estar vacío.");
            }

        } while (lenguajeFavorito.isEmpty());
    }
}
