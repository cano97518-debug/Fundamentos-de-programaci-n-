import java.util.Scanner;

public class Problema2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] opciones = {
            "Productos",
            "Punto de Venta",
            "Inventario",
            "Ventas",
            "Salida"
        };

        int opcionSeleccionada;

        do {
            MostrarMenu(opciones);
            opcionSeleccionada = LeerOpcion(scanner, opciones.length);

            if (opcionSeleccionada != -1) {
                EjecutarOpcion(opcionSeleccionada);
            }
        } while (opcionSeleccionada != 5);

        scanner.close();
    }

    public static void MostrarMenu(String opciones[]) {
        System.out.println("=======================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    public static int LeerOpcion(Scanner scanner, int totalOpciones) {
        System.out.print("Seleccione una opcion: ");
        String entrada = scanner.nextLine();

        if (entrada == null || entrada.trim().isEmpty()) {
            System.out.println("Error: La opcion no puede estar vacia.");
            return -1;
        }

        String limpia = entrada.trim();

        // Verificar que todos los caracteres sean dígitos
        for (int i = 0; i < limpia.length(); i++) {
            if (!Character.isDigit(limpia.charAt(i))) {
                System.out.println("Error: Opcion fuera de rango.");
                return -1;
            }
        }

        int opcion = Integer.parseInt(limpia);

        if (opcion < 1 || opcion > totalOpciones) {
            System.out.println("Error: Opcion fuera de rango.");
            return -1;
        }

        return opcion;
    }

    public static void EjecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
}