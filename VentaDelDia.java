
/**
 * Clase que representa la venta de boletos de un día en el museo.
 * Cada venta registra la fecha, los boletos vendidos y permite calcular el total.
 * @JuanQ 
 * @1.0
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VentaDelDia
{
  /** Fecha en que se realiza la venta. */
  private String fechaDeLaVenta;

  /** Lista de boletos vendidos en la fecha. */
  private List<BoletoMuseo> boletosVendidos; 

  /**
   * Construye una venta del día, inicializando la fecha y la lista de boletos.
   */
  public VentaDelDia() {
    fechaDeLaVenta = establecerFechaDeLaVenta();
    boletosVendidos = new ArrayList<>();
  }

  /**
   * Registra un nuevo boleto vendido en la lista.
   * 
   * @param boleto boleto a registrar en la venta
   */
  public void registrarVentaBoleto(BoletoMuseo boleto) {
    boletosVendidos.add(boleto);
  }

  /**
   * Calcula el monto total de la venta del día.
   * 
   * @return total de la venta en colones
   */
  public double calcularTotalVentaDelDia() {
    double total = 0.0;
    for (BoletoMuseo b : boletosVendidos) {
      total += b.getPrecio();
    }
    return total;
  }

  /**
   * Establece la fecha de la venta utilizando la fecha actual.
   * 
   * @return fecha en formato yyyy-MM-dd
   */
  private String establecerFechaDeLaVenta() {
    DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    return LocalDate.now().format(f);
  }

  /**
   * Representación legible de la venta del día.
   * Incluye fecha, cantidad de boletos, detalle y total.
   * 
   * @return cadena con toda la información de la venta
   */
  @Override
  public String toString() {
    String msg = "VentaDelDia\n";
    msg += " Fecha: " + fechaDeLaVenta + "\n";
    msg += " Cantidad de boletos: " + boletosVendidos.size() + "\n";
    msg += " Detalle:\n";
    for (BoletoMuseo b : boletosVendidos) {
      msg += " - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
    }
    msg += " Total: " + calcularTotalVentaDelDia();
    return msg;
  }
}
