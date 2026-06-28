package Recuperacion.Modelo;

import java.io.Serializable;

/**
 * Clase que Representa CuentaAhorro
 * Clase que hereda metodos y atributos desde la clase CuentaBancaria
 * @author Niranjan Sharma
 * @version 1.0
 */
public class  CuentaAhorro extends CuentaBancaria implements Serializable {
    /** Porcentaje de Interes que aplica a la cuenta **/
private double interes;

    /**
     * Crea una instancia de Cuenta de Ahorro con los datos proporcionados
     * @param IBAN Número de cuenta de la cuenta de Ahorro
     * @param saldo saldo de la cuenta del Ahorro
     * @param c1 titular de la cuenta del Ahorro
     * @param Interes Interes de la cuenta del Ahorro
     */
    public CuentaAhorro(String IBAN, double saldo, Cliente c1, double Interes){
    super(IBAN,saldo,c1);
    this.interes =Interes;
}

    /**
     * aplicarInteres es el metodo abstracto que hemos declarado en clase padre CuentaBancaria
     * Metodos sobreescritos
     * {@inheritDoc}
     *
     */
    @Override
    public void aplicarInteres(){
        double saldofinal=getSaldo()+(getSaldo()* interes /100);
        setSaldo(saldofinal);
        System.out.println("El saldo final después de aplicar Interés de "+ interes +"%"+ " es "+getSaldo());
    }

    /**
     * Getters
     * @return porcentaje de interes
     */
    public double getInteres() {
        return interes;
    }
}
