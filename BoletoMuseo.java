
/**
 * Clase que representa un boleto del museo.
 * Cada boleto tiene un precio, un número consecutivo y la fecha de emisión.
 * 
 * @author Juan Q.
 * @version 1.0
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BoletoMuseo
{
    /** Precio del boleto en colones. */
      private double precio;

      /** Número consecutivo del boleto. */
      private int numeroBoleto;

      /** Fecha de emisión del boleto en formato yyyy-MM-dd. */
      private String fechaEmision;

      /** Contador estático para generar números de boletos consecutivos. */
      private static int contador = 0;
      
    /**
   * Construye un boleto con un precio dado.
   * Asigna un número de boleto consecutivo y la fecha actual como fecha de emisión.
   *
   * @param precio precio del boleto
   */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador ++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }

    /**
   * Establece la fecha actual como fecha de emisión.
   *
   * @return fecha de emisión en formato yyyy-MM-dd
   */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM--dd");
        return LocalDate.now().format(f);  
    }
    
    /**
   * Devuelve la cantidad total de boletos creados.
   *
   * @return cantidad de boletos emitidos
   */
    public static int getContador() {
        return contador;
    }
    
    /**
   * Devuelve el número único de este boleto.
   *
   * @return número de boleto
   */
     public int getNumeroBoleto() {
        return numeroBoleto;
    }
    
    /**
   * Devuelve el precio de este boleto.
   *
   * @return precio del boleto
   */
    public double getPrecio(){
        return precio;
    }
    
     /**
   * Representación legible del boleto.
   *
   * @return cadena con número, precio y fecha de emisión
   */
  @Override
    public String toString() {
         String msg = "BoletoMuseo\n";
         msg += " Numero: " + numeroBoleto + "\n";
         msg += " Precio: " + precio + "\n";
         msg += " Fecha Emision: " + fechaEmision;
         return msg;
     }
}
