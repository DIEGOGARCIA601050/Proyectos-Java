package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class BiColas <T> implements Plantilla
{
    T bicola[];
    int tope=-1;

    public BiColas(T[] bicola)
    {
        this.bicola = bicola;
    }
    
    @Override
    public T elimina()
    {
        if (!vacia())
        {
            T objEliminado = bicola[0];
            for (int i = 0; i < bicola.length; i++)
            {
                if (i != bicola.length - 1)
                {
                    bicola[i] = bicola[i + 1];
                } else
                {
                    bicola[i] = null;
                }
            }
            tope--;
            return objEliminado;
        } else
        {
            System.out.println("bicola vacia");
            return null;
        }
    }
    public T eliminaAtras()
    {
        if (!vacia())
        {
            T objEliminado = bicola[tope];
            bicola[tope]=null;
            tope--;
            return objEliminado;
        } else
        {
            System.out.println("bicola vacia");
            return null;
        }
    }

    @Override
    public boolean llena()
    {
        return tope==bicola.length-1;
    }

    @Override
    public boolean vacia()
    {
        return tope==-1;
    }

    @Override
    public void inserta(Object obj)
    {
        if(!llena()){
            tope++;
            bicola[tope]=(T) obj;
        } else 
        {
            System.out.println("bicola llena");
        }
    }
    public void insertaEnfrente(Object obj)
    {
        if(!llena()){
            tope++;
            for (int i = tope; i > 0; i--)
            {
                bicola[i] = bicola[i-1];
            }
            bicola[0]=(T) obj;
        } else 
        {
            System.out.println("bicola llena");
        }
    }    
}
