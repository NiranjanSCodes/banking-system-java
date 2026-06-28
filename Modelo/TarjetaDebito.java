package Recuperacion.Modelo;

import java.io.Serializable;

/**
 * Clase que Representa Tarjeta de débito de la cuenta bancaria
 * Clase que hereda metodos y atributos desde la clase Tarjeta
 * @author Niranjan Sharma
 * @version 1.0
 */

public class TarjetaDebito extends Tarjeta implements Serializable {
    /**
     * Crea una instancia de tarjeta débito con los datos proporcionados
     * @param num_tarjeta  de tarjeta debito
     * @param cc es el cliente asociado a esa tarjeta débito
     * @param cb es la cuenta bancaria asociada a esa tarjeta débito
     */

    public TarjetaDebito(String num_tarjeta, Cliente cc, CuentaBancaria cb){
        super(num_tarjeta,cc,cb);
    }

    /**
     * Metodos sobreescritos
     * {@inheritDoc}
     * @param cantidad es el dinero que queremos retirar con tarjeta
     */

    @Override
    public void retirar(double cantidad){
        try {
            getCuenta().retirar(cantidad);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    /**
     * Metodo sobreescritos
     * {@inheritDoc}
     * @param cantidad es el dinero que queremos traspasar
     * @param destino es la cuenta bancaria donde queremos traspasar con tarjeta
     */
    @Override
    public void traspasar(double cantidad,CuentaBancaria destino ){
        try {
            getCuenta().traspasar(cantidad,destino);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

}
