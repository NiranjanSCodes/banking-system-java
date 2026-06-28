package Recuperacion.Servicio;

import Recuperacion.Modelo.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
/**
 * Clase Banco que gestiona clientes, cuentas y tarjetas
 * Centraliza la lógica principal del banco
 * @author Niranjan Sharma
 * @version 1.0
 */
public class Banco implements Serializable {
   private  TreeSet<Cliente> clientes=new TreeSet<>();
   private TreeSet<CuentaBancaria> cuentas=new TreeSet<>();
   private TreeSet<Tarjeta> tarjetas=new TreeSet<>();

    /**
     * Constructor de Banco
     * Inicializa los TreeSets vacios
     */
   public Banco(){
       clientes=new TreeSet<>();
       cuentas=new TreeSet<>();
       tarjetas=new TreeSet<>();
   }

   //Metodo para agregar cliente, tarjeta, cuenta

    /**
     * Metodo para añadir cliente al TreeSet
     * @param c es el cliente del banco
     *  Añade un cliente al Tree set evitando duplicados por DNI
     */
   public void agregarCliente(Cliente c){
       clientes.add(c);
   }
    /**
     * Metodo para añadir cuenta al TreeSet
     * @param cuenta es él cuenta del banco
     *  Añade una cuenta al Tree set evitando duplicados por IBAN
     */
   public void agregarCuenta(CuentaBancaria cuenta){
       cuentas.add(cuenta);
   }

    /**
     *  Metodo para agregar Tarjetas al TreeSets
     * @param tarjeta
     *  Añade una  tarjeta  al Tree set evitando duplicados por numero
     */
   public void agregarTarjeta(Tarjeta tarjeta){
       tarjetas.add(tarjeta);
   }

    /**
     * Metodo buscarCuenta para buscar las cuentas
     * @param iban es el número de cuenta que quiere mos buscar
     * @return CuentaBancaria que coincide con el iban que ha pasado como parametro
     * @return  null si no encontra la cuenta con iban
     */
   public CuentaBancaria buscarCuenta(String iban){
       for (CuentaBancaria cuenta:cuentas){
           if (cuenta.getIBAN().equals(iban)){
               return cuenta;
           }
       }
       return null;
   }
    /**
     * Metodo buscarTarjeta para buscar la tarjeta
     * @param numero es el número de tarjeta que quiere mos buscar
     * @return tarjeta que coincide con el número que ha pasado como parametro
     * @return  null si no encontra tarjeta
     */
   public Tarjeta buscarTarjeta(String numero){
       for(Tarjeta tarjeta:tarjetas){
           if (tarjeta.getNum_tarjeta().equals(numero)){
               return  tarjeta;
           }
       }
       return null;
   }

    /**
     *Guarda el estado actual de la aplicación en un fichero binario (datos.dat).
     *Se serializan las colecciones de clientes, cuentas y tarjetas
     * Para permitir su recuperación posterior.
     * El fichero utilizado es "datos.dat".
     *ObjectOutputStream escribe los datos
     * @return true si se guardó correctamente, false si no puede guardar por errores
     */
    public boolean guardardatos(){
        try {
            ObjectOutputStream os1 = new ObjectOutputStream(
                    new FileOutputStream("datos.dat"));
            os1.writeObject(clientes);
            os1.writeObject(cuentas);
            os1.writeObject(tarjetas);
            os1.close();
            System.out.println("Datos guardados Correctamente");
            return true;
        }catch (Exception e){
            System.out.println("Error al guardar: "+e.getMessage());
            return false;
        }

    }

    /**
     * Carga los datos desde fichero datos.dat
     * @return true si se cargo correctamente , false si no existe fichero
     */
    public boolean cargardatos(){
        File f=new File("datos.dat");
        if (!f.exists()){
            return false;
        }
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("datos.dat"));
                clientes = (TreeSet<Cliente>) ois.readObject();
                cuentas = (TreeSet<CuentaBancaria>) ois.readObject();
                tarjetas = (TreeSet<Tarjeta>) ois.readObject();
                ois.close();
                System.out.println("Datos cargados correctamente");
                return true;

            }catch (Exception e){
                System.out.println("Error al leer fichero"+e.getMessage());
                return false;
            }
        }

//Tabla Bidimensional
    /**
     * Muestra un informe de actividad por cliente.
     *
     * Para cada cliente calcula el importe de:
     * -Ingresos
     * -Retiradas
     * -Transferencias
     *
     * La información se obtiene recorriendo todas las cuentas bancarias y sus transacciones asociadas
     */

   public void mostrartabla(){
       //Tabla: [Cliente][0=ingresos,1=retiradas,2=transferencias]
       double[][] tabla = new double[clientes.size()][3];
       // Convertimos el TreeSet en una lista para poder trabajar con índices
       List<Cliente> listaClientes = new ArrayList<>(clientes);
       // Rellenar la tabla con los importes de las transacciones
       for(CuentaBancaria cuenta:cuentas){
           int indices=listaClientes.indexOf(cuenta.getTitular());
           for (Transaccion t:cuenta.getTransaccion()){
               if (t.getTipo()==TipoOperacion.INGRESO){
                   tabla [indices][0]+=t.getCantidad();
               } else if (t.getTipo()==TipoOperacion.RETIRADA) {
                   tabla[indices][1]+=t.getCantidad();
               }
               else{
                   tabla[indices][2]+= t.getCantidad();
               }

           }

       }
       // mostrar cabecera
       System.out.printf(
               "%-15s %-12s %-12s %-12s%n",
               "Cliente",
               "Ingresos",
               "Retiradas",
               "Transferencias"
       );
       //Mostrar datos
       for(int i=0;i< listaClientes.size();i++){
           System.out.printf("%-15s %-12s %-12s %-12s%n",listaClientes.get(i).getNombre(),tabla[i][0],tabla[i][1],tabla[i][2]);
       }
       }

       //Getters


    public TreeSet<Cliente> getClientes() {
        return clientes;
    }

    public TreeSet<CuentaBancaria> getCuentas() {
        return cuentas;
    }

    public TreeSet<Tarjeta> getTarjetas() {
        return tarjetas;
    }
}

