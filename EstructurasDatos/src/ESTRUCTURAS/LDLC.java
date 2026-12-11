/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class LDLC implements java.io.Serializable
{
 
    private Nodo r;
 
    /**
     * @return the r
     */
    public Nodo getR()
    {
        return r;
    }
 
    /**
     * @param r the r to set
     */
    public void setR(Nodo r)
    {
        this.r = r;
    }
 
    public void inserta(Nodo n)
    {
        if (n != null)
        {
            if (r == null)
            {
                r = n;
                r.setSig(n);
                r.setAnt(n);
            } else
            {
                if (n.getEt().compareTo(r.getSig().getEt()) < 0
                        || n.getEt().compareTo(r.getEt()) > 0)
                {
                    n.setSig(r.getSig());
                    n.setAnt(r);
                    r.getSig().setAnt(n);
                    r.setSig(n);
                    if (n.getEt().compareTo(r.getEt()) > 0)
                    {
                        r = n;
                    }
                } else
                {
                    Nodo aux = r.getSig();
                    while (true)
                    {
                        if (aux.getSig().getEt().compareTo(n.getEt()) > 0)
                        {
                            n.setSig(aux.getSig());
                            n.setAnt(aux);
                            aux.getSig().setAnt(n);
                            aux.setSig(n);
                            break;
                        } else
                        {
                            aux = aux.getSig();
                        }
                    }
                }
            }
        } else
        {
            System.out.println("no se puede insertar");
        }
    }
 
    public Nodo elimina(String et)
    {
        Nodo n = null;
        if (r == null)
        {
            System.out.println("lista vacia");
        } else
        {
            if (et.compareTo(r.getSig().getEt()) < 0
                    || et.compareTo(r.getEt()) > 0)
            {
                System.out.println("el dato no se encuentra en la lista");
            } else
            {
                if (et.equals(r.getSig().getEt()))
                {
                    n = r.getSig();
                    r.setSig(n.getSig());
                    r.getSig().setAnt(n.getAnt());
                    if (r == n)
                    {
                        r = null;
                    }
                } else
                {
                    Nodo aux = r.getSig();
                    while (true)
                    {
                        if (aux.getSig().getEt().equals(et))
                        {
                            n = aux.getSig();
                            aux.getSig().setAnt(aux);
                            aux.setSig(n.getSig());
                            if (n == r)
                            {
                                r = aux;
                            }
                            break;
                        } else
                        {
                            if (aux.getSig().getEt().compareTo(et) > 0)
                            {
                                break;
                            } else
                            {
                                aux = aux.getSig();
                            }
                        }
                    }
                }
            }
        }
        if (n != null)
        {
            n.setSig(null);
            n.setAnt(null);
        }
        return n;
 
    }
 
    public String desp()
    {
        String s = "";
        if (r != null)
        {
            Nodo aux = r.getSig();
            do
            {
                s += aux.getEt() + "\t";
                aux = aux.getSig();
            } while (aux != r.getSig());
        }
        return s;
    }
}