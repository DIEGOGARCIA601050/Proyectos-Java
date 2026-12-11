/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class ColaCircularDinamica
{
    Nodo atras=null;
    public void inserta(Nodo n)
    {
        if(n!=null)
        {
            if(atras!=null)
            {
                n.setSig(atras.getSig());
                atras.setSig(n);
            } else
            {
                n.setSig(n);
                atras=n;
            }
        } else 
        {
            System.out.println("no se puede insertar");
        }
    }
    
    public Nodo elimina()
    {
        Nodo n = null;
        if(atras!=null)
        {
            n=atras.getSig();
            if(atras!=n)
            {
                atras.setSig(null);
                n.setSig(null);
            } else 
            {
                atras=null;
            }
        } else
        {
            System.out.println("No hay datos que sacar");
        }
        return n;
    }
}
