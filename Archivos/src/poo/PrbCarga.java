/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo;

/**
 *
 * @author mikym
 */
public class PrbCarga
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        String s = (String) Archivos.carga("C:\\Users\\Lenovo\\Documents\\NetBeansProjects\\Archivos\\pato.dat");
        System.out.println(s);
        Integer i = (Integer) Archivos.carga("C:\\Users\\Lenovo\\Documents\\NetBeansProjects\\Archivos\\benjamin.dat");
        System.out.println(i);
    }
    
}
