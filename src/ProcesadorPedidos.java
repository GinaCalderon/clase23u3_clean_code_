import java.util.Locale;

public class ProcesadorPedidos {
    private static final double TASA_DESCUENTO_VIP = 0.15;
    private static final double TASA_DESCUENTO_CANTIDAD = 0.08;
    private static final double TASA_IMPUESTO = 0.15;
    private static final int CANTIDAD_MINIMA_DESCUENTO = 5;

    // TODO 1: Refactorizar nombres confusos y dividir este metodo extenso en
    // metodos cortos y cohesivos:
    // - calcularSubtotal(Pedido pedido)
    // - calcularDescuento(Pedido pedido, double subtotal) [15% si VIP; 8% si
    // cantidad >= 5; sino 0]
    // - formatearResumen(Pedido pedido, double totalFinal) [formato Locale.US]
    // Mantener la firma publica procesar(Pedido pedido) para preservar
    // compatibilidad con Main.java.
    public String procesar(Pedido pedido) {
        double subtotal = calcularSubtotal(pedido);
        double descuento = calcularDescuento(pedido, subtotal);
        double subtotalConDescuento = subtotal - descuento;
        double impuesto = subtotalConDescuento * TASA_IMPUESTO;
        double totalFinal = subtotalConDescuento + impuesto;

        return formatearResumen(pedido, totalFinal);
    }

    private double calcularSubtotal(Pedido pedido) {
        return pedido.getCantidad() * pedido.getPrecioUnitario();
    }

    private double calcularDescuento(Pedido pedido, double subtotal) {
        if (pedido.isEsVip()) {
            return subtotal * TASA_DESCUENTO_VIP;
        }

        if (pedido.getCantidad() >= CANTIDAD_MINIMA_DESCUENTO) {
            return subtotal * TASA_DESCUENTO_CANTIDAD;
        }

        return 0.0;
    }

    private String formatearResumen(Pedido pedido, double totalFinal) {
        return String.format(
                Locale.US,
                "Pedido %s (%s) -> Total=%.2f",
                pedido.getCodigo(),
                pedido.getCliente(),
                totalFinal);
    }
}