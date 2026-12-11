package ESTRUCTURAS;

public class Arbol implements java.io.Serializable
{

    private NodoArbol r;

    /**
     * @param r
     * @param n
     * @return nodoArbol
     */
    public NodoArbol inserta(NodoArbol r, NodoArbol n)
    {
        if (n != null)
        {
            if (r == null)
            {
                return n;
            } else
            {
                if (n.getEt().compareTo(r.getEt()) < 0)
                {
                    if (r.getIzq() == null)
                    {
                        n.padre = r;
                    }
                    r.setIzq(inserta(r.getIzq(), n));
                    r = balancearArbol(r);
                    //return r.getIzq();
                } else
                {
                    if (r.getDer() == null)
                    {
                        n.padre = r;
                    }
                    r.setDer(inserta(r.getDer(), n));
                    r = balancearArbol(r);
                    //return r.getDer();
                }
            }
        }
        return r;
    }

    public NodoArbol inserta(NodoArbol n)
    {
        if (n != null)
        {
            if (r == null)
            {
                r=n;
                return n;
            } else
            {
                if (n.getEt().compareTo(r.getEt()) < 0)
                {
                    if (r.getIzq() == null)
                    {
                        n.padre = r;
                    }
                    r.setIzq(inserta(r.getIzq(), n));
                    r = balancearArbol(r);
                    //return r.getIzq();
                } else
                {
                    if (r.getDer() == null)
                    {
                        n.padre = r;
                    }
                    /*if (r.getEt().equals(n.getEt()))
                    {
                        r=n;
                        return r;
                    }*/
                    r.setDer(inserta(r.getDer(), n));
                    r = balancearArbol(r);
                    //return r.getDer();
                }
            }
        }
        r.setIzq(balancearArbol(r.getIzq()));
        r.setDer(balancearArbol(r.der));
        return r;
    }

    public NodoArbol getR()
    {
        return r;
    }

    /**
     * @param r the arr to set
     */
    public void setR(NodoArbol r)
    {
        this.r = r;
    }

    public void enOrden(NodoArbol r)
    {
        if (r != null)
        {
            enOrden(r.getIzq());
            System.out.println(r.getEt() + "");
            enOrden(r.getDer());
        }
    }

    public void preOrden(NodoArbol r)
    {
        if (r != null)
        {
            System.out.println(r.getEt() + "");
            preOrden(r.getIzq());
            preOrden(r.getDer());
        }
    }

    public void postOrden(NodoArbol r)
    {
        if (r != null)
        {
            postOrden(r.getIzq());
            postOrden(r.getDer());
            System.out.println(r.getEt() + "");
        }
    }

    public int cuenta(NodoArbol r)
    {
        int cuenta = 0;
        if (r != null)
        {
            cuenta += cuenta(r.getIzq());
            cuenta += cuenta(r.getDer());
            return cuenta + 1;
        }
        return cuenta;
    }

    public NodoArbol busca(String et, NodoArbol r)
    {
        if (r == null)
        {
            return new NodoArbol("no se encontró " + et, "no se encontró " + et);
        }
        if (et.equals(r.getEt()))
        {
            return r;
        }
        if (et.compareTo(r.getEt()) < 0)
        {
            return busca(et, r.getIzq());
        } else
        {
            return busca(et, r.getDer());
        }
    }

    public NodoArbol buscaSE(NodoArbol r)
    {
        if (r.getIzq().getIzq() != null)
        {
            return buscaSE(r.getIzq());
        }
        return r;
    }

    public NodoArbol[] elimina(NodoArbol arr[], String s, NodoArbol r)
    {
        if (r == null)
        {
            arr[0] = null;
            arr[1] = null;
        } else
        {
            if (r.getEt().equals(s))
            {
                arr[0] = r;
                if (r.getIzq() == null
                        && r.getDer() == null)
                {
                    arr[1] = null;
                } else
                {
                    if (!(r.getIzq() != null
                            && r.getDer() != null))
                    {
                        if (r.getIzq() != null)
                        {
                            arr[1] = r.getIzq();
                        } else
                        {
                            arr[1] = r.getDer();
                        }
                    } else
                    {
                        if (r.getDer().getIzq() == null)
                        {
                            r.getDer().setIzq(r.getIzq());
                            arr[1] = r.getDer();
                        } else
                        {
                            NodoArbol se = buscaSE(r.getDer());
                            arr[1] = se.getIzq();
                            se.setIzq(se.getIzq().getDer());
                            arr[1].setIzq(r.getIzq());
                            arr[1].setDer(r.getDer());
                        }
                    }
                }
                arr[0].setDer(null);
                arr[0].setIzq(null);
            } else
            {
                if (r.getEt().compareTo(s) > 0)
                {
                    elimina(arr, s, r.getIzq());
                    r.setIzq(arr[1]);
                } else
                {
                    elimina(arr, s, r.getDer());
                    r.setDer(arr[1]);
                }
                arr[1] = r;
            }
        }
        return arr;
    }

    public NodoArbol balancearArbol(NodoArbol root)
    {
        if (root == null)
        {
            return root;
        }
        int resultados[] =
        {
            cuenta(root.getDer()), cuenta(root.getIzq())
        };
        if (resultados[0] < resultados[1])
        {
            root = rotacionAlaDerecha(root, (int) resultados[1] / 2);
        } else if (resultados[0] > resultados[1])
        {
            root = rotacionAlaIzquierda(root, resultados[0] / 2);
            NodoArbol aux2 = root;
            /*while (aux.getDer() != null)
            {
            aux = aux.getDer();
            }
            while (aux.padre != null)
            {
            System.out.println("revisando el nodo " + aux.getEt());
            int cuentaDer = cuenta(aux.getDer());
            int cuentaIzq = cuenta(aux.getIzq());
            if (Math.abs(cuentaIzq - cuentaDer) > 1)
            {
            if (cuentaDer > 1 || cuentaIzq > 1)
            {
            if (cuentaDer < cuentaIzq)
            {
            NodoArbol padre = aux.padre;
            padre.setIzq(rotacionAlaDerecha(aux, (int) cuentaIzq / 2));
            aux.padre = padre;
            } else if (cuentaDer > cuentaIzq)
            {
            NodoArbol padre = aux.padre;
            padre.setDer(rotacionAlaIzquierda(aux, (int) cuentaDer / 2));
            padre.getDer().padre = padre;
            }
            }
            }
            aux = aux.padre;
            }
            while (aux.getIzq() != null)
            {
            aux = aux.getIzq();
            }
            while (aux.padre != null)
            {
            int cuentaDer = cuenta(aux.getDer());
            int cuentaIzq = cuenta(aux.getIzq());
            if (cuentaDer > 1 || cuentaIzq > 1)
            {
            if (cuentaDer < cuentaIzq)
            {
            NodoArbol padre = aux.padre;
            padre.setIzq(rotacionAlaDerecha(aux, (int) cuentaIzq / 2));
            padre.getIzq().padre = padre;
            } else if (cuentaDer > cuentaIzq)
            {
            NodoArbol padre = aux.padre;
            padre.setDer(rotacionAlaIzquierda(aux, (int) cuentaDer / 2));
            padre.getDer().padre = padre;
            }
            }
            aux = aux.padre;
            }*/
        }
        return root;
    }

    public NodoArbol rotacionAlaDerecha(NodoArbol root, int numeroDeRotaciones)
    {
        NodoArbol nuevoRoot = null;
        for (; numeroDeRotaciones > 0; numeroDeRotaciones--)
        {
            if (Math.abs(cuenta(root.getIzq()) - cuenta(root.getDer())) < 2)
            {
                return root;
            }
            nuevoRoot = root.getIzq();
            if (nuevoRoot == null)
            {
                return root;
            }
            while (nuevoRoot.getDer() != null)
            {
                NodoArbol izq = nuevoRoot.getDer();
                while (izq.getIzq() != null)
                {
                    izq = izq.getIzq();
                }
                izq.setIzq(nuevoRoot);
                nuevoRoot = nuevoRoot.getDer();
                izq.getIzq().setDer(null);
                nuevoRoot.getIzq().padre = izq;
            }
            nuevoRoot.setDer(root);
            nuevoRoot.padre = null;
            root.padre = nuevoRoot;
            root.setIzq(null);
            root = nuevoRoot;
        }
        
        return root;
    }

    public NodoArbol rotacionAlaIzquierda(NodoArbol root, int numeroDeRotaciones)
    {
        NodoArbol nuevoRoot = null;
        for (; numeroDeRotaciones > 0; numeroDeRotaciones--)
        {
            if (Math.abs(cuenta(root.getIzq()) - cuenta(root.getDer())) < 2)
            {
                return root;
            }
            nuevoRoot = root.getDer();
            if (nuevoRoot == null)
            {
                return root;
            }
            while (nuevoRoot.getIzq() != null)
            {
                NodoArbol der = nuevoRoot.getIzq();
                while (der.getDer() != null)
                {
                    der = der.getDer();
                }
                der.setDer(nuevoRoot);
                nuevoRoot = nuevoRoot.getIzq();
                der.getDer().setIzq(null);
                nuevoRoot.getDer().padre = der;
            }

            nuevoRoot.setIzq(root);
            nuevoRoot.padre = null;
            root.padre = nuevoRoot;
            root.setDer(null);
            root = nuevoRoot;
        }
        
        return root;
    }

    public boolean equals(Arbol otroArbol)
    {
        return this.r == otroArbol.r;
    }
}
