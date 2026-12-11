/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class PilasE <T> implements Plantilla
{
    T pila[];
    int tope=-1;
    
    public PilasE(T[] arr)
    {
        this.pila=arr;
    }

    @Override
    public void inserta(Object obj)
    {
        if(!llena()){
            tope++;
            pila[tope]=(T) obj;
        } else 
        {
        System.out.println("Pila llena");
        }
    }

    @Override
    public Object elimina()
    {
        if(!vacia()){
            return pila[tope--];
        } else 
        {
            System.out.println("Pila vacia");
            return null;
        }
    }
    public T conseguir()
    {
        return pila[tope];
    }
    @Override
    public boolean llena()
    {
        return tope==pila.length-1;
    }

    @Override
    public boolean vacia()
    {
        return tope==-1;
    }
}
