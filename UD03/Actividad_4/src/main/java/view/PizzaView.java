package view;

import java.math.BigDecimal;
import java.util.Scanner;

public class PizzaView {
    private final Scanner scanner = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("\n=== MENÚ PIZZERÍA ===");
        System.out.println("1. Añadir pizza");
        System.out.println("2. Modificar pizza");
        System.out.println("3. Eliminar pizza");
        System.out.println("4. Buscar pizzas");
        System.out.println("0. Salir");
        return leerEntero("Opción: ");
    }

    public int mostrarMenuSecundario() {
        System.out.println("\n=== BUSCAR PIZZAS ===");
        System.out.println("1. Buscar por Id");
        System.out.println("2. Buscar por nombre");
        System.out.println("0. Volver al menú principal");
        return leerEntero("Opción: ");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarObjeto(Object objeto) {
        System.out.println(objeto);
    }

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public BigDecimal leerBigDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return new BigDecimal(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número decimal válido.");
            }
        }
    }

    public boolean leerBoolean(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String respuesta = scanner.nextLine().trim();
            if (respuesta.equalsIgnoreCase("true")) {
                return true;
            } else if (respuesta.equalsIgnoreCase("false")) {
                return false;
            }
            System.out.println("Introduce true o false.");
        }
    }

    public int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número entero válido.");
            }
        }
    }
}
