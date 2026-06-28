package Recuperacion.Modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


/**
 * Clase que Representa Cuenta bancaria
 * Permite realizar ingreso retiro y traspaso del dinero
 *
 * @author Niranjan Sharma
 * @version 1.0
 */

public abstract class CuentaBancaria implements Comparable<CuentaBancaria>, Serializable {
    /**Número delCuenta Bancaria */
    private String IBAN;
    /*Saldo actual en la cuenta Bancaria */
    private double saldo;
    /*Cliente que tiene cuenta Bancaria */
   private Cliente titular;
    /*Transaccion que realiza cliente */
    private List<Transaccion> transaccion;

    /**
     * Crea una instancia de CuentaBancaria con los datos proporcionados
     *
     * @param IBAN numero del cuentaBancaria
     * @param saldo Saldo de la Cuenta
     * @param c1 Titular de la Cuenta
     */

    public CuentaBancaria(String IBAN,double saldo,Cliente c1 ){
        this.IBAN=IBAN;
        this.saldo=saldo;
        this.titular =c1;
        this.transaccion=new ArrayList<>();
    }

    /**
     * Metodo para ingresar dinero
     * @param cantidad  de dinero a ingresar
     */
    public void ingresar(double cantidad){
        if (cantidad<=0){
            System.out.println("Introduzca la cantidad correcta");
        }
        else{
            saldo += cantidad;
            Transaccion t1 = new Transaccion(TipoOperacion.INGRESO, cantidad);
            transaccion.add(t1);
            System.out.println("Se ha ingresado el importe " + cantidad + "en la cuenta" + IBAN);
        }
    }

    /**
     * Metodo para retirar dinero
     * @param cantidad  a retirar
     */
    public void retirar(double cantidad) throws Exception{
        if (cantidad<=0){
            throw  new Exception("Introduzca la cantidad correcta");
        } else if (saldo< cantidad) {
            throw new Exception("No tienes saldo suficiente para retirar");
        }
        else {
                saldo -= cantidad;
                Transaccion t2 = new Transaccion(TipoOperacion.RETIRADA, cantidad);
                transaccion.add(t2);

            }

    }
    /* Getters para obtener getIBAN */
    public String getIBAN() {
        return IBAN;
    }
    /* Getters para obtener Transaccion */
    public List<Transaccion> getTransaccion() {
        return transaccion;
    }
    /* Getters para obtener Titular de cuenta bancaria */
    public Cliente getTitular() {
        return titular;
    }

    /**
     * Metodo para traspasar dinero de una cuenta a otra
     * @param cantidad de dinero a traspasar
     * @param destino es la cuenta que deseamos traspasar
     */

    public void traspasar(double cantidad, CuentaBancaria destino)throws Exception{
        if (cantidad<=0){
            throw new Exception("Introduzca la cantidad correcta");
        }
        else if (saldo < cantidad) {
                throw new Exception("No tienes saldo suficiente para retirar");
            }
        else {
                saldo -= cantidad;
                destino.ingresar(cantidad);
                Transaccion t3 = new Transaccion(TipoOperacion.TRASPASO, cantidad, destino);
                transaccion.add(t3);
                System.out.println("Se ha transpasado a la  cuenta " + destino.getIBAN());
            }

    }
    /* Getters para obtener saldo */
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Metodo para mostrar historial del movimiento en la cuenta
     */

    public void mostrarHistorial(){
        for(Transaccion historaial:transaccion){
            if (historaial.getTipo()==TipoOperacion.TRASPASO){
                System.out.println("Cuenta del Destino- "+historaial.getTraspaso().getIBAN());
                System.out.println(historaial.getFecha()+"  Tipo- "+historaial.getTipo()+" Cantidad- "+historaial.getCantidad());
                System.out.println("Saldo Actual del cuenta del destino: "+historaial.getTraspaso().getSaldo());
            }
            else {
                System.out.println(historaial.getFecha()+"  Tipo-  " + historaial.getTipo() + "   Cantidad- " + historaial.getCantidad());
            }
        }

    }
    public abstract void aplicarInteres();
    /**
     *
     * @param o   the reference object with which to compare.
     * @return true si los objetos son iguales
     * @return  false si los objetos son nulos
     * @return true  si  iban de la cuenta  son iguales
     * @return false si iban son diferentes
     */
@Override
    public boolean equals (Object o){
        if (this==o) return true;
        if (o==null) return false;
        CuentaBancaria otro=(CuentaBancaria)  o;
        return this.IBAN.equals(otro.IBAN);
}

    /**
     *
     * @param c the reference object with which to compare.
     * @return  0 cuando este objeto son exactamente iguales [aquí tree set no deja añadir]
     * @return  negativo cuando este objeto va antes alfabeticamente
     *
     */

@Override
    public int compareTo(CuentaBancaria c){
    return this.IBAN.compareTo(c.IBAN);
}
}
