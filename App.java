package Recuperacion;

import Recuperacion.Modelo.*;
import Recuperacion.Servicio.Banco;
import Recuperacion.Vista.Menu;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeSet;

/**
 * Programa Principal
 * Punto de inicio de la aplicación bancaria
 * @author Niranjan Sharma
 * @version 1.0
 */

public class App {
    public static Scanner tec = new Scanner(System.in);

    public static void main(String[] args) {
        Banco banco = new Banco();
        Menu menu = new Menu(banco);
        menu.iniciar();
    }
}
