package modelo;

import java.time.LocalDate;

public class Pedido {

    private static int contadorID = 1;

    private int id;
    private int cantidad;
    private String talla;
    private String tela;
    private String color_tela;
    private String detalles;

    private double valor_unitario = 0;
    private double valor_total = 0;

    private String cliente = "Sin asignar";
    private String estado = "Pendiente";
    private LocalDate fecha_creacion;

    public Pedido(int cantidad, String talla, String tela, String color_tela, String detalles) {
        this.id = contadorID++;
        this.cantidad = cantidad;
        this.talla = talla;
        this.tela = tela;
        this.color_tela = color_tela;
        this.detalles = detalles;
        this.fecha_creacion = LocalDate.now();

        actualizarValorTotal();
    }

    // ------------ GETTERS / SETTERS -------------
    public int getId() { return id; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        actualizarValorTotal();
    }

    public String getTalla() { return talla; }
    public void setTalla(String talla) { this.talla = talla; }

    public String getTela() { return tela; }
    public void setTela(String tela) { this.tela = tela; }

    public String getColor_tela() { return color_tela; }
    public void setColor_tela(String color_tela) { this.color_tela = color_tela; }

    public String getDetalles() { return detalles; }
    public void setDetalles(String detalles) { this.detalles = detalles; }

    public double getValor_unitario() { return valor_unitario; }
    public void setValor_unitario(double valor_unitario) {
        this.valor_unitario = valor_unitario;
        actualizarValorTotal();
    }

    public double getValor_total() { return valor_total; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDate getFecha_creacion() { return fecha_creacion; }

    // ------------ Actualizar total -------------
    private void actualizarValorTotal() {
        this.valor_total = this.cantidad * this.valor_unitario;
    }

    @Override
    public String toString() {
        return """
                ===============================
                ID: %d
                Cliente: %s
                Estado: %s
                Fecha de creación: %s
                Cantidad: %d
                Talla: %s
                Tela: %s
                Color de tela: %s
                Detalles extras: %s
                Valor unitario: %s
                Valor total: %.2f
                ===============================
                """.formatted(
                        id, cliente, estado, fecha_creacion,
                        cantidad, talla, tela, color_tela,
                        detalles,
                        (valor_unitario == 0 ? "No asignado" : valor_unitario),
                        valor_total
                );
    }
}

