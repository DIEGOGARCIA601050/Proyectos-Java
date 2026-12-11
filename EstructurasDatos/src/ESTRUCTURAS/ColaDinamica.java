/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class ColaDinamica
{
    Nodo frente=null;
    Nodo atras=null;
    public void inserta(Nodo n)
    {
        if(n!=null)
        {
            atras=n;
            if(frente==null)
            {
                frente=n;
            } else 
            {
                frente.setSig(n);
            }
        } else 
        {
            System.out.println("no se puede insertar");
        }
    }
    public Nodo elimina()
    {
        Nodo n=null;
        if(frente!=null)
        {
            n=frente;
            if(!frente.equals(atras))
            {
                if(frente==atras)
                {
                    frente=null;
                    atras=null;
                } else
                {
                    frente=frente.getSig();
                    n.setSig(null);
                }
            }
        }
        return n;
    }
}
