package view;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class PizzaView {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("\n=== MENÚ PIZZERÍA ===");
        System.out.println("1. Listar pizzas");
        System.out.println("2. Añadir pizza");
        System.out.println("3. Modificar pizza");
        System.out.println("4. Eliminar pizza");
        System.out.println("5. Buscar pizzas");
        System.out.println("6. Mostrar resumen");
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

    public void mostrarLista(List<?> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay resultados.");
        } else {
            for (Object elemento : lista) {
                System.out.println(elemento);
            }
        }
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
