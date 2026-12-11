/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author mikym
 */
public class Archivos
{

    public static void guarda(Object obj, String s)
    {
        try
        {
            FileOutputStream fos = new FileOutputStream(s);
            ObjectOutputStream arch = new ObjectOutputStream(fos);
            arch.writeObject(obj);
            arch.close();
        } catch (FileNotFoundException ex)
        {
            System.out.println("Mijo el archivo no fue encontrado");;
        } catch (Exception ex)
        {
            System.out.println("Error... " + ex.toString());
        }
    }

    public static Object carga(String s)
    {
        Object obj = null;
        try
        {
            FileInputStream fos = new FileInputStream(s);
            ObjectInputStream arch = new ObjectInputStream(fos);
            obj = arch.readObject();
            arch.close();
        } catch (FileNotFoundException ex)
        {
            System.out.println("Mijo el archivo no fue encontrado");;
        } catch (Exception ex)
        {
            System.out.println("Error... " + ex.toString());
        }
        return obj;
    }
    
    public static void guarda(Object obj[], String s)
    {
        try
        {
            FileOutputStream fos = new FileOutputStream(s);
            ObjectOutputStream arch = new ObjectOutputStream(fos);
            arch.writeObject(obj);
            arch.close();
        } catch (FileNotFoundException ex)
        {
            System.out.println("Mijo el archivo no fue encontrado");;
        } catch (Exception ex)
        {
            System.out.println("Error... " + ex.toString());
        }
    }

    public static Object[] cargaArreglos(String s)
    {
        Object obj[] = null;
        try
        {
            FileInputStream fos = new FileInputStream(s);
            ObjectInputStream arch = new ObjectInputStream(fos);
            obj = (Object[]) arch.readObject();
            arch.close();
        } catch (FileNotFoundException ex)
        {
            System.out.println("Mijo el archivo no fue encontrado");;
        } catch (Exception ex)
        {
            System.out.println("Error... " + ex.toString());
        }
        return obj;
    }
    
    public static void guarda(Object obj[][], String s)
    {
        try
        {
            FileOutputStream fos = new FileOutputStream(s);
            ObjectOutputStream arch = new ObjectOutputStream(fos);
            arch.writeObject(obj);
            arch.close();
        } catch (FileNotFoundException ex)
        {
            System.out.println("Mijo el archivo no fue encontrado");;
        } catch (Exception ex)
        {
            System.out.println("Error... " + ex.toString());
        }
    }

    public static Object[][] cargaMatriz(String s)
    {
        Object obj[][] = null;
        try
        {
            FileInputStream fos = new FileInputStream(s);
            ObjectInputStream arch = new ObjectInputStream(fos);
            obj = (Object[][]) arch.readObject();
            arch.close();
        } catch (FileNotFoundException ex)
        {
            System.out.println("Mijo el archivo no fue encontrado");;
        } catch (Exception ex)
        {
            System.out.println("Error... " + ex.toString());
        }
        return obj;
    }
}
