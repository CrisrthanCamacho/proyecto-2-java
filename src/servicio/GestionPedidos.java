package servicio;

import java.util.ArrayList;
import java.util.Scanner;
import modelo.Pedido;

public class GestionPedidos {

    private static ArrayList<Pedido> listaPedidos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }
    }

    public static Pedido buscarPedidoPorID(int id) {
        for (Pedido p : listaPedidos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // ----------- AGREGAR -----------
    public static void agregarPedido() {
        int cantidad = leerEntero("Ingrese la cantidad: ");
        System.out.print("Ingrese la talla: ");
        String talla = scanner.nextLine();
        System.out.print("Ingrese la tela: ");
        String tela = scanner.nextLine();
        System.out.print("Ingrese el color de la tela: ");
        String color_tela = scanner.nextLine();
        System.out.print("Ingrese detalles extras del pedido: ");
        String detalles = scanner.nextLine();

        Pedido pedido = new Pedido(cantidad, talla, tela, color_tela, detalles);
        listaPedidos.add(pedido);

        System.out.println("Pedido agregado correctamente! ID: " + pedido.getId() + "\n");
    }

    // ----------- MOSTRAR -----------
    public static void mostrarPedidos() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.\n");
            return;
        }

        for (Pedido p : listaPedidos) {
            System.out.println(p);
        }
    }

    // ----------- ELIMINAR -----------
    public static void eliminarPedido() {
        int id = leerEntero("Ingrese ID del pedido a eliminar: ");
        Pedido p = buscarPedidoPorID(id);

        if (p == null) {
            System.out.println("No existe un pedido con ese ID.\n");
            return;
        }

        listaPedidos.remove(p);
        System.out.println("Pedido eliminado correctamente.\n");
    }

    // ----------- EDITAR -----------
    public static void editarPedido() {
        int id = leerEntero("Ingrese ID del pedido a editar: ");
        Pedido p = buscarPedidoPorID(id);

        if (p == null) {
            System.out.println("No existe ese ID.\n");
            return;
        }

        System.out.println("Deje en blanco para no modificar.");

        System.out.print("Nuevo cliente (" + p.getCliente() + "): ");
        String cliente = scanner.nextLine();
        if (!cliente.isEmpty()) p.setCliente(cliente);

        System.out.print("Nuevo estado (" + p.getEstado() + "): ");
        String estado = scanner.nextLine();
        if (!estado.isEmpty()) p.setEstado(estado);

        System.out.print("Nueva talla (" + p.getTalla() + "): ");
        String talla = scanner.nextLine();
        if (!talla.isEmpty()) p.setTalla(talla);

        System.out.print("Nueva tela (" + p.getTela() + "): ");
        String tela = scanner.nextLine();
        if (!tela.isEmpty()) p.setTela(tela);

        System.out.print("Nuevo color (" + p.getColor_tela() + "): ");
        String color = scanner.nextLine();
        if (!color.isEmpty()) p.setColor_tela(color);

        System.out.print("Nuevos detalles (" + p.getDetalles() + "): ");
        String detalles = scanner.nextLine();
        if (!detalles.isEmpty()) p.setDetalles(detalles);

        System.out.print("Nueva cantidad (" + p.getCantidad() + "): ");
        String cant = scanner.nextLine();
        if (!cant.isEmpty()) {
            try { p.setCantidad(Integer.parseInt(cant)); }
            catch (Exception e) { System.out.println("Cantidad inválida."); }
        }

        System.out.print("Nuevo valor unitario (" + p.getValor_unitario() + "): ");
        String valor = scanner.nextLine();
        if (!valor.isEmpty()) {
            try { p.setValor_unitario(Double.parseDouble(valor)); }
            catch (Exception e) { System.out.println("Valor inválido."); }
        }

        System.out.println("Pedido actualizado.\n");
    }

    // ----------- ORDENAR -----------
    public static void ordenarPedidos() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos.\n");
            return;
        }

        System.out.println("""
                1. ID
                2. Valor unitario
                3. Valor total
                4. Cantidad
                """);

        int opcion = leerEntero("Elija: ");

        if (opcion == 1) listaPedidos.sort((a, b) -> Integer.compare(a.getId(), b.getId()));
        else if (opcion == 2) listaPedidos.sort((a, b) -> Double.compare(a.getValor_unitario(), b.getValor_unitario()));
        else if (opcion == 3) listaPedidos.sort((a, b) -> Double.compare(a.getValor_total(), b.getValor_total()));
        else if (opcion == 4) listaPedidos.sort((a, b) -> Integer.compare(a.getCantidad(), b.getCantidad()));
        else {
            System.out.println("Opción inválida.\n");
            return;
        }

        System.out.println("Pedidos ordenados.\n");
    }

    // ----------- BUSCAR -----------
    public static void buscarPedidos() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos.\n");
            return;
        }

        System.out.println("""
                1. Buscar por estado
                2. Buscar por cliente
                """);

        int opcion = leerEntero("Elija: ");
        ArrayList<Pedido> resultados = new ArrayList<>();

        if (opcion == 1) {
            System.out.print("Estado: ");
            String estado = scanner.nextLine().toLowerCase();
            for (Pedido p : listaPedidos) {
                if (p.getEstado().toLowerCase().contains(estado)) resultados.add(p);
            }
        }
        else if (opcion == 2) {
            System.out.print("Cliente: ");
            String cliente = scanner.nextLine().toLowerCase();
            for (Pedido p : listaPedidos) {
                if (p.getCliente().toLowerCase().contains(cliente)) resultados.add(p);
            }
        }
        else {
            System.out.println("Opción inválida.\n");
            return;
        }

        if (resultados.isEmpty()) System.out.println("Sin resultados.\n");
        else resultados.forEach(System.out::println);
    }
}
