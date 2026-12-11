/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class MultiLista implements java.io.Serializable
{

    private Nodo2 r;

    /**
     * @return the r
     */
    public Nodo2 getR()
    {
        return r;
    }

    /**
     * @param r the r to set
     */
    public void setR(Nodo2 r)
    {
        this.r = r;
    }

    public Nodo2 inserta(Nodo2 n, String c[], int nivel, Nodo2 r)
    {
        if (c.length - 1 == nivel)
        {
            int cuenta = 0;
            if (r != null)
            {
                if (r.getArr() != null)
                {
                    Nodo2 nodoServicio = (Nodo2) r.getArr();
                    if (nodoServicio.getObj() instanceof Services servicio)
                    {
                        if (servicio.lleno(nodoServicio.getAbj()))
                        {
                            return nodoServicio.getAbj();
                        }
                    }
                }
            }
            Lista l = new Lista();
            l.setRoot(r);
            l.inserta(n);
            System.out.println("inserto:" + n);
            return n;
        } else
        {
            Nodo2 aux = busca(r, c[nivel]);
            if (aux != null)
            {
                System.out.println("Se encontro: " + aux.getEt());
                Nodo2 nuevoNodo = (Nodo2) inserta(n, c, nivel + 1, aux.getAbj());
                aux.setAbj(nuevoNodo);
                nuevoNodo.setArr(aux);
            }
            return r;
        }
    }

    public Nodo inserta(Nodo n, String c[], int nivel, Nodo r)
    {
        if (c.length - 1 == nivel)
        {
            LDLC l = new LDLC();
            l.setR(r);
            l.inserta(n);
            System.out.println("inserto:" + n.getEt());
            return l.getR();
        } else
        {
            Nodo aux = busca(r, c[nivel]);
            if (aux != null)
            {
                System.out.println("encontro: " + aux.getEt());
                aux.setAbj(inserta(n, c, nivel + 1, aux.getAbj()));
                if (n.getArr() == null)
                {
                    n.setArr(aux.getArr());
                }
            }
            return r;
        }
    }

    public Nodo busca(Nodo r, String et)
    {
        if (r != null)
        {
            Nodo aux = r.getSig();
            do
            {
                if (aux.getEt().equals(et))
                {
                    return aux;
                }
                aux = aux.getSig();
            } while (aux != r.getSig());
        }
        return null;
    }

    public Nodo2 busca(Nodo2 r, String et)
    {
        if (r != null)
        {
            Nodo2 aux = r;
            do
            {
                if (aux.getEt().equals(et))
                {
                    return (Nodo2) aux;
                }
                aux = aux.getSig();
            } while (aux != r);
        }
        return null;
    }

    public Nodo2 buscaRecursivo(Nodo2 r, String et)
    {
        Nodo2 nodoEncontrado=null;
        if (r != null)
        {
            
            Nodo2 aux = r;
            do
            {
                if (aux.getEt().equals(et))
                {
                    return (Nodo2) aux;
                }
                nodoEncontrado=buscaRecursivo(aux.getAbj(), et);
                if (nodoEncontrado!=null)
                {
                    return nodoEncontrado;
                }
                aux = aux.getSig();
            } while (aux != r);
        }
        return nodoEncontrado;
    }
    
    public void desp(Nodo2 r, String n)
    {
        if (r != null)
        {
            Nodo2 aux = (Nodo2) r.getSig();
            do
            {
                System.out.println(n + aux.getEt() + "");
                desp(aux.getAbj(), n + "  ");
                aux = (Nodo2) aux.getSig();
            } while (aux != r.getSig());
        }
    }

    /*public void desp(Nodo2 r, String n)
    {
        if (r!= null)
        {
            Nodo2 aux = r.getSig();
            do
            {
                if (aux instanceof Nodo2 a)
                {
                    if(aux.getArr()==null)
                    {
                        System.out.println(n+a.getEt()+"\n");
                    }
                    desp(a.getAbj(), n + "\t");
                }
                aux=aux.getSig();
            } while (aux!=r.getSig());
        }
    }*/
    public Nodo2 elimina(String n, String c[], int nivel, Nodo2 r)
    {
        Nodo2 obj[] = new Nodo2[c.length];
        if (c.length - 1 == nivel)
        {
            Lista l = new Lista();
            l.setRoot(r.getAbj());
            obj[0] = (Nodo2) l.elimina(n);
            obj[1] = (Nodo2) l.getRoot();
            System.out.println("inserto:" + n);
            obj[0].setArr(null);
            return l.getRoot();
        } else
        {
            Nodo2 aux = busca(r, c[nivel]);
            if (aux != null)
            {
                    System.out.println("encontro: " + aux.getEt());
                    obj[0] =  r;
                    r = aux.getAbj();
            }
            return obj[0];
        }
    }
}
