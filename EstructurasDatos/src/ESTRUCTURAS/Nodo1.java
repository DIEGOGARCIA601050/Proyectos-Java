/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class Nodo1
{
    int edad;
    Nodo1 next;

    public Nodo1(int edad)
    {
        this.edad = edad;
    }
    
    
    
    public void setSig(Nodo1 n)
    {
        this.next=n;
    }
    public Nodo1 getSig()
    {
        return this.next;
    }

    @Override
    public String toString()
    {
        return "Nodo1{" + "edad=" + edad + '}';
    }
    
}
