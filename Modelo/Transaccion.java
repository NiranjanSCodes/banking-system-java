package Recuperacion.Modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase que Representa Transaccion que pueda realizar el usuario
 * Permite realizar transacciones como ingreso, retiro y traspaso del dinero
 *
 * @author Niranjan Sharma
 * @version 1.0
 */
public class Transaccion implements Serializable {
    /*Tipo de operación que quiere realizar usuario */
    private TipoOperacion tipo;
    /*Cantidad del dinero a ingresar*/
    private double cantidad;
    /*Cuenta bancaria para traspasar el dinero*/
    private CuentaBancaria traspaso;
    /*Fecha para ver el transaccion realizada */
    private LocalDateTime fecha= LocalDateTime.now();
    /* transient le dice a Java que no serialice ese campo porque DateTime formatter no es serializable*/
    transient DateTimeFormatter format=DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private String fechahoy= fecha.format(format);



    /**
     * Crea una instancia de transaccion con los datos proporcionados
     * @param tipo de operacion que desea usuario
     * @param cantidad del dinero al ingresar retirar y traspasar
     *
     */
    public Transaccion(TipoOperacion tipo,double cantidad){
        this.tipo=tipo;
        this.cantidad=cantidad;
    }
    // Constructor para traspaso
    /**
     * Crea una instancia de transaccion con los datos proporcionados solo para traspaso
     * @param tipo de operacion que desea usuario
     * @param cantidad del dinero al ingresar retirar y traspasar
     *
     */
    public Transaccion(TipoOperacion tipo,double cantidad,CuentaBancaria traspaso){
        this.tipo=tipo;
        this.cantidad=cantidad;
        this.traspaso=traspaso;
        this.fecha=LocalDateTime.now();

    }

    /**
     * En esta clase el atributo Tipo es privado
     * No podemos usar tipo directamente fuera de esta clase.
     * Es obligatorio crear getters para atributos privados para usar fuera de la clase
      * @return devuelve el tipo de operacion que hace el usuario
     */
    public TipoOperacion getTipo() {
        return tipo;
    }

    /**
     * Getter que devuelve cantidad del dinero para poder usar en otra clase
     * @return cantidad del dinero
     */

    public double getCantidad() {
        return cantidad;
    }

    /**
     * Getter que devuelve número de la cuenta bancaria IBAN para poder usar en otra clase
     * @return
     */
    public CuentaBancaria getTraspaso() {
        return traspaso;
    }

    /**
     * Getter que devuelve la fecha actual util para mostrar en cada transaccion
     * @return
     */
    public LocalDateTime getFecha() {
        return fecha;
    }
}
