package Recuperacion.Modelo;

import java.io.Serializable;
import java.util.ArrayList;
/**
 * Clase que Representa Tarjeta de credito de la cuenta bancaria
 * Clase que hereda metodos y atributos desde la clase Tarjeta
 * @author Niranjan Sharma
 * @version 1.0
 */
public class TarjetaCredito extends Tarjeta implements Serializable {
    /** Un array list para guardar Transaccion realizadas con tarjeta de credito  **/
    protected ArrayList<Transaccion> transaccionsc;

    /**
     *  Crea una instancia de tarjeta credito con los datos proporcionados
     * @param num_tarjeta es la numero de tarjeta de la tarjeta credito
     * @param cc es el cliente asociada a esa tarjeta
     * @param cb es la cuenta bancaria asociada a esa tarjeta
     */
    public TarjetaCredito(String num_tarjeta, Cliente cc, CuentaBancaria cb){
        super(num_tarjeta,cc,cb);
        this.transaccionsc=new ArrayList<>();
    }

    /**
     *
     * @param cantidad es el dinero que queremos retirar con tarjeta de credito
     * Cuando realizamos un retiro creamos la transaccion y lo guardamos esa transaccion a arraylist
     */
    @Override
    public void retirar(double cantidad){
        Transaccion tc1=new Transaccion(TipoOperacion.RETIRADA,cantidad);
        transaccionsc.add(tc1);
    }

    /**
     *
     * @param cantidad es el dinero que queremos traspasar
     * @param destino es la cuenta bancaria donde queremos traspasar con tarjeta de credito
     * Cuando realizamos un traspaso creamos la transaccion y lo guardamos esa transaccion a arraylist
     */
    @Override
    public void traspasar(double cantidad,CuentaBancaria destino) throws Exception{
        if (cantidad<=0){
            throw new Exception("Introduzca la cantidad correcta");
        } else if (getCuenta().getSaldo()<cantidad) {
            throw new Exception("No tienes saldo suficiente para retirar");
        } else{

        Transaccion tc2=new Transaccion(TipoOperacion.TRASPASO,cantidad,destino);
        transaccionsc.add(tc2);
        }
    }

    /**
     * Este metodo traspasa todos los transaccion guardado en arraylist a aarraylist principal
     * Recorre todos los transaccion y ejecuta esa accion sobre cuenta bancaria del origen
     * una vez se traspasa a la cuenta del origen lo borramos del arraylist.
     */
    public void aplicarOperaciones(){
        for (Transaccion operacionpendiente:transaccionsc){
            if (operacionpendiente.getTipo()==TipoOperacion.TRASPASO){
                try {
                    getCuenta().traspasar(operacionpendiente.getCantidad(),operacionpendiente.getTraspaso());
                }catch (Exception e ){
                    System.out.println(e.getMessage());
                }

            }
            else{
                try {
                    getCuenta().retirar(operacionpendiente.getCantidad());
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
        }
        transaccionsc.clear();
    }

    /**
     * Este metodo muestra todos los operacion pendiente de actualizar recorriendo array
     */
    public  void mostraroperaciones(){
        for(Transaccion operacionpendiente:transaccionsc){
            if (operacionpendiente.getTipo()==TipoOperacion.TRASPASO){
                System.out.println("Tipo: "+operacionpendiente.getTipo()+"         Cantidad: "+operacionpendiente.getCantidad()+"  Cuenta Destinataria: "+operacionpendiente.getTraspaso().getIBAN());
            }
            else{
                System.out.println("Tipo: "+operacionpendiente.getTipo()+"         Cantidad: "+operacionpendiente.getCantidad());
            }
        }
    }
}
