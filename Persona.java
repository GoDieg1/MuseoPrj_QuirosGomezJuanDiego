
/**
 * @JuanQ (your name)
 * @version 1.0
 */
public class Persona
{

  /** Nombre de la persona. */
  private String nombre;

  /** Identificación de la persona. */
  private String identificacion;

  /** Boleto asignado a la persona. */
  private BoletoMuseo miBoleto;

  /**
   * Construye una persona con nombre e identificación.
   * 
   * @param nombre nombre de la persona
   * @param ident identificación de la persona
   */
  public Persona(String nombre, String ident) {
    this(nombre);
    identificacion = ident;
  }

  /**
   * Construye una persona con nombre.
   * 
   * @param nombre nombre de la persona
   */
  public Persona(String nombre) {
    this.nombre = nombre;
  }

  /**
   * Asigna la identificación de la persona.
   * 
   * @param pIdentificacion identificación a asignar
   */
  public void setIdentificacion(String pIdentificacion) {
    identificacion = pIdentificacion;
  }

  /**
   * Asigna un boleto a la persona.
   * 
   * @param pMiBoleto boleto de museo a asignar
   */
  public void asignarBoleto(BoletoMuseo pMiBoleto) {
    miBoleto = pMiBoleto;
  }

  /**
   * Devuelve el número del boleto asignado.
   * 
   * @return número del boleto si existe
   */
  public int consultarMiNumeroDeBoleto() {
    return miBoleto.getNumeroBoleto();
  }

  /**
   * Representación legible de la persona y su boleto.
   * 
   * @return cadena con nombre, identificación y datos del boleto
   */
  @Override
  public String toString() {
    String msg = "Persona\n";
    msg += " Nombre: " + nombre + "\n";
    msg += " Identificacion: " + identificacion + "\n";
    if (miBoleto != null) {
      msg += " Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
    } else {
      msg += " Boleto asignado: (ninguno)\n";
    }
    return msg;
  }
}