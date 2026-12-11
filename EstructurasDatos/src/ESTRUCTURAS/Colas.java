/*
 * Click nbfs:
 * Click nbfs:
 */
package ESTRUCTURAS;

import java.io.Serializable;

/**
 *
 * @author garcd
 */
public class Colas<T> implements Serializable
{

    private T cola[];
    private int tope = -1;

    public Colas(T[] cola)
    {
        this.cola = cola;
    }

    public void inserta(T obj)
    {
        if (!llena())
        {
            tope++;
            cola[tope] = (T) obj;
        } else
        {
            System.out.println("cola llena");
        }
    }

    public T elimina()
    {
        if (!vacia())
        {
            T objEliminado = cola[0];
            for (int i = 0; i < cola.length; i++)
            {
                if (i != cola.length - 1)
                {
                    cola[i] = cola[i + 1];
                } else
                {
                    cola[i] = null;
                }
            }
            tope--;
            return objEliminado;
        } else
        {
            System.out.println("cola vacia");
            return null;
        }
    }
    public T eliminaR(int i)
    {
        if (!vacia())
        {
            T eliminado=cola[i];
            if(i==tope)
            {
                cola[i]=null;
                return eliminado;
            }
            cola[i]=eliminaR(i+1);
            return eliminado;
        } else
        {
            System.out.println("cola vacia");
            return null;
        }
    }

    public T conseguir()
    {
        return cola[tope];
    }

    public boolean llena()
    {
        return tope == cola.length - 1;
    }

    public int length()
    {
        return tope;
    }

    public boolean vacia()
    {
        return tope == -1;
    }

    @Override
    public Colas clone()
    {
        return new Colas(cola.clone());
    }
}
