import java.util.Scanner;

public class Problema1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] productos = new String[10][4];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el codigo del producto " + (i + 1) + ": ");
            productos[i][0] = scanner.nextLine();

            System.out.print("Ingrese el nombre del producto " + (i + 1) + ": ");
            productos[i][1] = scanner.nextLine();

            System.out.print("Ingrese el precio del producto " + (i + 1) + ": ");
            productos[i][2] = scanner.nextLine();

            System.out.print("Ingrese la cantidad del producto " + (i + 1) + ": ");
            productos[i][3] = scanner.nextLine();
        }

        int stockTotal = 0;
        int productosAgotados = 0;
        int mayorStock = Integer.parseInt(productos[0][3].trim());
        String codigoMayor = productos[0][0];

        for (int i = 0; i < 10; i++) {
            int cantidad = Integer.parseInt(productos[i][3].trim());
            stockTotal = stockTotal + cantidad;

            if (cantidad <= 0) {
                productosAgotados = productosAgotados + 1;
            }

            if (cantidad > mayorStock) {
                mayorStock = cantidad;
                codigoMayor = productos[i][0];
            }
        }

        System.out.println("Stock Total = " + stockTotal);
        System.out.println("Productos Agotados = " + productosAgotados);
        System.out.println("Mayor Stock = " + mayorStock);
        System.out.println("Codigo Mayor Stock = " + codigoMayor);

        scanner.close();
    }
}


