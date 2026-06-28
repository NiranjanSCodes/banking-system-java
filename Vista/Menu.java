package Recuperacion.Vista;

import Recuperacion.Modelo.*;
import Recuperacion.Servicio.Banco;
import java.util.Scanner;
/**
 * Clase Menu que controla la interacción con el usuario
 * Contiene todos los menús y operaciones del programa
 * @author Niranjan Sharma
 * @version 1.0
 *
 */

public class Menu {
    private Scanner tec;
    private Banco banco;

    /*Variable de  Cuenta bancaria*/
    private CuentaBancaria cuentaOrigen;
    private CuentaBancaria cuentaDestino;

    /*Variable de Tarjeta*/
    private TarjetaDebito tarjetaDebito;
    private TarjetaCredito tarjetaCredito;
    /**
     * Constructor de Menu
     * @param banco objeto Banco con todos los datos
     */
    public Menu(Banco banco){
        this.banco=banco;
        tec=new Scanner(System.in);
        if(!banco.cargardatos()){
            cargarDatosIniciales();
        }
        else{
            //Recuperar los objetos del Treeset
            cuentaOrigen= banco.buscarCuenta("ES12345678910");
            cuentaDestino= banco.buscarCuenta("ES91011112131415");
            tarjetaDebito=(TarjetaDebito) banco.buscarTarjeta("1234");
            tarjetaCredito=(TarjetaCredito) banco.buscarTarjeta("5678");
        }
    }

    /**
     * Crea los DatosIniciales
     */
    public void cargarDatosIniciales(){
        Cliente c1=new Cliente("Ana","Y6977010C");
        Cliente c2=new Cliente("juan","Y6977034K");
        banco.agregarCliente(c1);
        banco.agregarCliente(c2);
        cuentaOrigen=new CuentaCorriente("ES12345678910",1000,c1);
        cuentaDestino=new CuentaAhorro("ES9101112131415",0,c2,5);
        banco.agregarCuenta(cuentaOrigen);
        banco.agregarCuenta(cuentaDestino);

        tarjetaDebito=new TarjetaDebito("1234",c1,cuentaOrigen);
        tarjetaCredito=new TarjetaCredito("5678",c1,cuentaOrigen);
        banco.agregarTarjeta(tarjetaDebito);
        banco.agregarTarjeta(tarjetaCredito);
    }
    /**
     * Inicia el bucle principal del menu
     */
    public void iniciar(){
        boolean exit=true;
        while (exit){
            mostrarMenuPrincipal();
            int opcion=tec.nextInt();
            switch (opcion){
                case 1:mostrarSaldo();break;
                case 2:  ingresarDinero();         break;
                case 3:  retirarDinero();          break;
                case 4:  realizarTransferencia();  break;
                case 5:  mostrarHistorial();       break;
                case 6:  retirarConTarjeta();      break;
                case 7:  transferirConTarjeta();   break;
                case 8:  tarjetaCredito.mostraroperaciones(); break;
                case 9:  actualizarOperaciones();  break;
                case 10: aplicarInteres();         break;
                case 11: banco.mostrartabla();     break;
                case 12:banco.guardardatos();
                exit=false;break;
                default:
                    System.out.println("opcion Incorrecta");break;
            }
        }
        System.out.println("Gracias por usar nuestra aplicacion de Gestion Bancaria");
    }
    //-Metodos principal del Menu

    private void mostrarMenuPrincipal(){
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1.  Ver saldo actual");
        System.out.println("2.  Ingresar dinero");
        System.out.println("3.  Retirar dinero");
        System.out.println("4.  Transferencia");
        System.out.println("5.  Historial de transacciones");
        System.out.println("6.  Retirar con tarjeta");
        System.out.println("7.  Transferir con tarjeta");
        System.out.println("8.  Ver operaciones pendientes");
        System.out.println("9.  Aplicar operaciones pendientes");
        System.out.println("10. Aplicar interés (Cuenta Ahorro)");
        System.out.println("11. Ver informe de actividad");
        System.out.println("12. Guardar y Salir");
        System.out.print("Selecciona una opción: ");
    }
    private void mostrarSaldo(){
        System.out.println("Saldo actual cuenta origen: " + cuentaOrigen.getSaldo() + "€");
        System.out.println("Saldo actual cuenta destino: " + cuentaDestino.getSaldo() + "€");
    }
    /**
     * Metodo para ingresar dinero
     */
    private void ingresarDinero() {
        System.out.print("Cantidad a ingresar: ");
        double cantidad = tec.nextDouble();
        cuentaOrigen.ingresar(cantidad);
    }
    /*  Método para retirar dinero*/
    private void retirarDinero() {
        System.out.print("Cantidad a retirar: ");
        double cantidad = tec.nextDouble();
        try {
            cuentaOrigen.retirar(cantidad);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     *  Metodo para traspasar dinero de una cuenta a otra
     *  *@param cantidad de dinero a traspasar
     *  *@param cuentaDestino es la cuenta que deseamos traspasar
     */

    private void realizarTransferencia() {
        System.out.print("Cantidad a transferir: ");
        double cantidad = tec.nextDouble();
        try {
            cuentaOrigen.traspasar(cantidad, cuentaDestino);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    /*Método para mostrar historial del movimiento en la cuenta*/

    private void mostrarHistorial() {
        boolean quit = true;
        while (quit) {
            System.out.println("1. Historial cuenta origen");
            System.out.println("2. Historial cuenta destino");
            System.out.println("3. Salir");
            int opcion = tec.nextInt();
            switch (opcion) {
                case 1: cuentaOrigen.mostrarHistorial(); break;
                case 2: cuentaDestino.mostrarHistorial(); break;
                case 3: quit = false; break;
            }
        }
    }
    /**Retirar dinero con tarjeta */
    private void retirarConTarjeta() {
        boolean tarjeta = true;
        while (tarjeta) {
            System.out.println("1. Tarjeta Débito");
            System.out.println("2. Tarjeta Crédito");
            System.out.println("3. Salir");
            int opcion = tec.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Cantidad: ");
                    double cantidadd = tec.nextDouble();
                    tarjetaDebito.retirar(cantidadd); break;
                case 2:
                    System.out.print("Cantidad: ");
                    double cantidadc = tec.nextDouble();
                    tarjetaCredito.retirar(cantidadc); break;
                case 3: tarjeta = false; break;
            }
        }
    }
    /*Hacer transferencia con tarjeta */

    private void transferirConTarjeta() {
        boolean traspaso = true;
        while (traspaso) {
            System.out.println("1. Tarjeta Débito");
            System.out.println("2. Tarjeta Crédito");
            System.out.println("3. Salir");
            int tipotraspaso = tec.nextInt();
            switch (tipotraspaso) {
                case 1:
                    System.out.print("Cantidad: ");
                    double cantidadd = tec.nextDouble();
                    tarjetaDebito.traspasar(cantidadd, cuentaDestino); break;
                case 2:
                    try {
                        System.out.print("Cantidad: ");
                        double cantidadc = tec.nextDouble();
                        tarjetaCredito.traspasar(cantidadc, cuentaDestino);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }break;
                case 3: traspaso = false; break;
            }
        }
    }
    /*Actualizar operaciones Pendientes */
    private void actualizarOperaciones() {
        tarjetaCredito.aplicarOperaciones();
    }

  /*Metodo para aplicarInteres*/

    private void aplicarInteres() {
        cuentaDestino.aplicarInteres();
    }
}
