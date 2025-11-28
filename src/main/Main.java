package main;

import java.util.Scanner;
import servicio.GestionPedidos;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {

            System.out.println("""
                    ===== SISTEMA DE PEDIDOS =====
                    1. Agregar Pedido
                    2. Mostrar Pedidos
                    3. Editar Pedido
                    4. Eliminar Pedido
                    5. Ordenar Pedidos
                    6. Buscar Pedidos
                    7. Salir
                    """);

            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(scanner.nextLine());

            if (opcion == 1) GestionPedidos.agregarPedido();
            else if (opcion == 2) GestionPedidos.mostrarPedidos();
            else if (opcion == 3) GestionPedidos.editarPedido();
            else if (opcion == 4) GestionPedidos.eliminarPedido();
            else if (opcion == 5) GestionPedidos.ordenarPedidos();
            else if (opcion == 6) GestionPedidos.buscarPedidos();
            else if (opcion == 7) System.out.println("Saliendo...");
            else System.out.println("Opción no válida.\n");
        }

        scanner.close();
    }
}
