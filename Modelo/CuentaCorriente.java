package Recuperacion.Modelo;

import java.io.Serializable;

/**
 * Clase que Representa Cuenta corriente
 * Clase que hereda metodos y atributos desde la clase CuentaBancaria
 * @author Niranjan Sharma
 * @version 1.0
 */
public class CuentaCorriente extends CuentaBancaria implements Serializable {
    /**
     *  Crea una instancia de Cuenta Corriente con los datos proporcionados
     * @param IBAN Número de cuenta de la cuenta corriente
     * @param saldo saldo disponible en la cuenta corriente
     * @param c1 titular de la cuenta corriente
     */
    public CuentaCorriente(String IBAN, double saldo, Cliente c1){
        super(IBAN,saldo,c1);
    }
    /**
     * aplicarInteres es el metodo abstracto que hemos declarado en clase padre CuentaBancaria
     * Metodos sobreescritos
     * {@inheritDoc}
     *
     */
    @Override
    public void aplicarInteres(){
        System.out.println("No se aplica Interés en Cuenta Corriente.Tienes que crear cuenta de Ahorro");
    }

}
