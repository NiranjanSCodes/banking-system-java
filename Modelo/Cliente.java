package Recuperacion.Modelo;

import java.io.Serializable;

/**
 * Clase que Representa cliente de la cuenta bancaria
 *
 * @author Niranjan Sharma
 * @version 1.0
 */
public class Cliente implements Comparable<Cliente>, Serializable {
    /* Nombre del Cliente */
    private String nombre;
    /* DNI del Cliente */
    private String dni;
    /**
     * Crea una instancia de Cliente con los datos proporcionados
     *
     * @param nombre nombre del cliente
     * @param DNI del cliente
     *
     */
    public Cliente(String nombre,String DNI){
        this.nombre=nombre;
        this.dni=DNI;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param o   the reference object with which to compare.
     * @return true si los objetos son iguales
     * @return  false si los objetos son nulos
     * @return true  si  dni son iguales
     * @return false si dni son diferentes
     */
    @Override
    public boolean equals(Object o){
        if (this==o) return true;
        if ((o==null)|| !(o instanceof Cliente)) return false;
        Cliente otro= (Cliente) o;
        return this.dni.equals(otro.dni);
    }

    @Override
    public int hashCode() {
        return dni.hashCode();
    }

    /**
     *
     * @param otro the reference object del tipo cliente which to compare
     * Cuando dos nombres son iguales se compara con DNi
     * @return  negativo cuando este objeto va antes alfabeticamente
     * @return positivo cuando este objeto va después alfabeticamente y el objeto que comparamos va antes
     * @return 0 cuando este objeto son exactamente iguales
     * Si dos nombres son iguales se compara con su dni
     */
    @Override
    public  int compareTo(Cliente otro){
        int resultado=this.nombre.compareTo(otro.nombre);
        if (resultado==0){
            return this.dni.compareTo(otro.dni);
        }
        return  resultado;
    }
}
