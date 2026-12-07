
import java.util.ArrayList;
import java.util.Scanner;

public class SystemaAcceso {

    // CONSTANTES
    private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";

    private static final int EDAD_MINIMA = 1;
    private static final int EDAD_MAXIMA = 110;

    private static final int MAYORIA_EDAD = 18;
    private static final int LIMITE_JOVEN = 26;
    private static final int LIMITE_ADULTO = 65;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Persona> colaAcceso = new ArrayList<>();

        colaAcceso.add(new Persona("48712234M", "Sergio", 25));
        colaAcceso.add(new Persona("12345678Z", "Ausion", 15));
        colaAcceso.add(new Persona("00000001T", "Agus", -18));

        validarDniLista(colaAcceso, scanner);                                       // Validar y corregir DNI
        clasificarPorEdades(colaAcceso, scanner);                                   // Validar edad y clasificar personas

        scanner.close();
    }

    // VALIDACION DE DNI DE TODAS LAS PERSONAS
    private static void validarDniLista(
            ArrayList<Persona> colaAcceso, Scanner scanner) {

        for (Persona persona : colaAcceso) {
            validarDni(persona, scanner);
        }
    }

    // VALIDACION Y CORRECCION INDIVIDUAL DEL DNI
    private static void validarDni(Persona persona, Scanner scanner) {

        String nombre = persona.getNombre();

        System.out.println("-----------------------------------------");

        while (!comprobarDni(persona.getDni())) {

            System.out.println("El DNI de " + nombre + " NO ES VALIDO");

            System.out.println("Introduzca un DNI correcto:");

            String nuevoDni = scanner.next().trim().toUpperCase();

            persona.setDni(nuevoDni);
        }

        System.out.println("El DNI de " + nombre + " ES VALIDO");
    }

    // COMPROBACION DEL DNI
    private static boolean comprobarDni(String dni) {

        if (dni == null) {
            return false;
        }

        dni = dni.trim().toUpperCase();

        if (!dni.matches("[0-9]{8}[A-Z]")) {                                // Comprobar formato
            return false;
        }

        int numero = Integer.parseInt(dni.substring(0, 8));                       // Obtener numero
        char letraCalculada = LETRAS_DNI.charAt(numero % 23);                     // Calcular letra

        return dni.charAt(8) == letraCalculada;
    }

    // VALIDACION Y CORRECCION DE EDAD
    private static int validarEdad(
            int edad, String nombre, Scanner scanner) {

        System.out.println("-----------------------------------------");

        while (edad < EDAD_MINIMA || edad > EDAD_MAXIMA) {

            System.out.println("La edad del usuario " +
                    nombre + " es INCORRECTA");

            System.out.println("Introduzca una edad entre " +
                    EDAD_MINIMA + " y " + EDAD_MAXIMA + ":");

            if (!scanner.hasNextInt()) {

                scanner.next();

                System.out.println("Debe introducir un numero entero.");

                continue;
            }

            edad = scanner.nextInt();
        }

        System.out.println("La edad del usuario " +
                nombre + " es CORRECTA");

        return edad;
    }

    // CLASIFICACION POR EDADES
    private static void clasificarPorEdades(
            ArrayList<Persona> colaAcceso, Scanner scanner) {

        for (Persona persona : colaAcceso) {

            String nombre = persona.getNombre();
            String dni = persona.getDni();

            int edad = validarEdad(
                    persona.getEdad(), nombre, scanner);

            persona.setEdad(edad);                                                      // Actualizar edad de la persona

            System.out.println("-----------------------------------------");

            if (edad < MAYORIA_EDAD) {

                System.out.println("El usuario " + nombre +
                        " con DNI: " + dni +
                        " tiene el acceso denegado");

            } else if (edad < LIMITE_JOVEN) {

                System.out.println("El usuario " + nombre +
                        " con DNI: " + dni +
                        " tiene acceso a la categoria JOVEN");

            } else if (edad < LIMITE_ADULTO) {

                System.out.println("El usuario " + nombre +
                        " con DNI: " + dni +
                        " tiene acceso a la categoria ADULTO");

            } else {

                System.out.println("El usuario " + nombre +
                        " con DNI: " + dni +
                        " tiene acceso a la categoria SENIOR");
            }
        }
    }
}
