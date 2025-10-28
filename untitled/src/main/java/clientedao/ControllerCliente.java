package clientedao;



import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

    public class ControllerCliente {
        private static final Scanner sc = new Scanner(System.in);

        public static String leerNoVacio(String prompt) {
            while (true) {
                System.out.print(prompt);
                String s = sc.nextLine().trim();
                if (!s.isEmpty()) return s;
                System.out.println("Este campo es obligatorio. Intenta de nuevo.");
            }
        }

        public static LocalDate leerFecha(String prompt) {
            while (true) {
                System.out.print(prompt + " (YYYY-MM-DD): ");
                String s = sc.nextLine().trim();
                try {
                    return LocalDate.parse(s);
                } catch (DateTimeParseException e) {
                    System.out.println("Formato inválido. Usa YYYY-MM-DD.");
                }
            }
        }

        public static int leerEntero(String prompt) {
            while (true) {
                System.out.print(prompt);
                String s = sc.nextLine().trim();
                try {
                    return Integer.parseInt(s);
                } catch (NumberFormatException e) {
                    System.out.println("Introduce un número entero válido.");
                }
            }
        }

        public static String leerLinea() {
            return sc.nextLine();
        }
    }


