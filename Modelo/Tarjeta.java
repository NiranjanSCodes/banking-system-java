package Recuperacion.Modelo;

import java.io.Serializable;

/**
 * Clase abstracta que Representa tarjeta
 * Es la clase abstracta porque los dos tipos de tarjeta funciona de forma diferente aunque heredan de esta clase.
 *
 * @author Niranjan Sharma
 * @version 1.0
 */
public abstract class Tarjeta implements Comparable <Tarjeta>, Serializable {
    /* Numero de la tarjeta*/
    protected String num_tarjeta;
    /* Tarjeta asociada al cliente */
    private Cliente titular;
    /* Tarjeta asociada a la Cuenta bancaria  */
    private CuentaBancaria cuenta;
    /**
     * @param num_tarjeta Numero de la tarjeta
     * @param c  cliente el titular de la tarjeta
     * @param cb  CuentaBancaria asociada con la tarjeta
     *
     */
    public Tarjeta(String num_tarjeta,Cliente c,CuentaBancaria cb){
        this.num_tarjeta=num_tarjeta;
        this.titular =c;
        this.cuenta =cb;
    }

    /**
     * Getter para obtener titular de cuenta
     * @return titular  del cuenta
     */

    public Cliente getTitular() {
        return titular;
    }

    /**
     * Getter para obtener él cuenta relacionada con tarjeta
     * @return  cuenta asociada con la tarjeta
     */

    public CuentaBancaria getCuenta() {
        return cuenta;
    }

    /**
     * Getter para obtener él numero de la tarjeta
     * @return
     */
    public String getNum_tarjeta() {
        return num_tarjeta;
    }

    /**
     * Retira cantidad del dinero desde cuenta bancaria
     * @param cantidad es el dinero que queremos retirar con tarjeta
     *
     */
    public abstract void  retirar(double cantidad);
    /**
     * Traspasar una cantidad de dinero a una cuenta bancaria usando tarjeta
     * @param cantidad es el dinero que queremos traspasar
     * @param   destino es la cuenta bancaria donde queremos traspasar con tarjeta
     *
     */
    public abstract void  traspasar(double cantidad,CuentaBancaria destino) throws Exception;

    @Override
    public boolean equals(Object o){
        if (this==o)return true;
        if (o==null)return false;
        Tarjeta otro= (Tarjeta) o;
        return this.num_tarjeta.equals(otro.num_tarjeta);
    }
    public int compareTo( Tarjeta t ){
        return this.num_tarjeta.compareTo(t.num_tarjeta);
    }
}
