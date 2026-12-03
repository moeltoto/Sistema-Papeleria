/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import modelo.DetalleVenta;
import modelo.Venta;

/**
 *
 * @author dggas
 */
public class TicketUtil {
    private TicketUtil() {}

    public static String exportarTicket(Venta venta, double montoRecibido, double vuelto) throws IOException {
        String nombreArchivo = String.format("Ticket_V%04d.txt", venta.getIdVenta());

        try (FileWriter fw = new FileWriter(nombreArchivo);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println("================================================");
            pw.println("            PAPELERÍA EL ESTUDIANTE             ");
            pw.println("================================================");
            pw.printf("Ticket Nro  : V-%04d%n", venta.getIdVenta());
            pw.println("Fecha       : " + venta.getFechaFormateada());
            pw.println("Atendido por: " + venta.getUsuario().getNombre() + " (" + venta.getUsuario().getRol() + ")");
            pw.println("Método Pago : " + venta.getTipoPago().getNombre());
            pw.println("------------------------------------------------");
            pw.println("CANT  PRODUCTO                     SUBTOTAL (S/)");
            pw.println("------------------------------------------------");

            for (DetalleVenta d : venta.getDetalles()) {
                String nombreCorto = d.getProducto().getNombre();
                if (nombreCorto.length() > 26) {
                    nombreCorto = nombreCorto.substring(0, 26);
                }
                pw.printf("%-5d %-28s %10.2f%n", d.getCantidad(), nombreCorto, d.calcularSubtotal());
            }

            pw.println("------------------------------------------------");
            pw.printf("SUBTOTAL      : S/ %10.2f%n", venta.calcularSubtotalBruto());
            pw.printf("DESCUENTO     : S/ %10.2f%n", venta.getDescuento());
            pw.printf("TOTAL A PAGAR : S/ %10.2f%n", venta.calcularTotal());
            pw.printf("RECIBIDO      : S/ %10.2f%n", montoRecibido);
            pw.printf("VUELTO        : S/ %10.2f%n", vuelto);
            pw.println("================================================");
            pw.println("           ¡Gracias por su preferencia!         ");
        }
        return nombreArchivo;
    }
}
