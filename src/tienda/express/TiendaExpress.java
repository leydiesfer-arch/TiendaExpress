/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tienda.express;

/**
 *
 * @author leydiesfer-arch
 */
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class TiendaExpress {
     public static void main(String[] args) {
         try (Scanner sc = new Scanner(System.in)) {
             List<Double> carrito = new ArrayList<>();
             ejecutar(sc, carrito);
         }
    }

    private static void ejecutar(Scanner sc, List<Double> carrito) {
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion(sc);
            continuar = ejecutar(opcion, carrito, sc);
        }
    }

    private static void mostrarMenu() {
        System.out.println("1. Agregar producto\n3. Pagar\n4. Salir");
    }

    private static int leerOpcion(Scanner sc) {
        System.out.print("Ingrese opción: ");
        return sc.nextInt();
    }

    private static boolean ejecutar(int opcion, List<Double> carrito, Scanner sc) {
        return switch (opcion) {
            case 1 -> {System.out.print("Ingrese precio del producto: ");
                double precio = sc.nextDouble();
                agregarProducto(carrito, precio); yield true;
            }
            case 3 -> {pagar(carrito, sc);yield true;
            }
            case 4 -> {System.out.println("Gracias por su compra"); yield false;
            }
            default -> {System.out.println("Opción inválida"); yield true;
            }
        };
    }

    private static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("→ Producto agregado con precio: " + precio);
    }

    private static double subtotal(List<Double> precios) {
        double s = 0;
        for (double p : precios) s += p;
        return s;
    }

    private static double impuesto(double base, double tasa) {
        return base * tasa;
    }

    private static double total(double base, double imp) {
        return base + imp;
    }

    private static void confirmarCompra(String correo, double total) {
        System.out.printf("Mail a %s por $%.2f%n", correo, total);
    }

    private static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("Carrito vacío. Por favor, agrega productos primero.");
            return;
        }
        System.out.print("Ingrese su correo electrónico: ");
        String correo = sc.next();
        double sub = subtotal(carrito);
        double imp = impuesto(sub, 0.15);
        double tot = total(sub, imp);
        System.out.println("Reporte de compra:");
        System.out.printf("Subtotal: $%.2f%n", sub);
        System.out.printf("Impuesto (15%%): $%.2f%n", imp);
        System.out.printf("Total a pagar: $%.2f%n", tot);
        confirmarCompra(correo, tot);
        carrito.clear();
    }
}

   
   
