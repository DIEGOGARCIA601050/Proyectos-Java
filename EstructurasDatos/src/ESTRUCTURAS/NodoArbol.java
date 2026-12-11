package ESTRUCTURAS;

public class NodoArbol implements java.io.Serializable
{
    String et;
    Object obj;
    NodoArbol der;
    NodoArbol izq;
    NodoArbol padre;

    public NodoArbol(String et, Object obj)
    {
        this.et = et;
        this.obj = obj;
    }

    public NodoArbol getIzq()
    {
        return izq;
    }

    public void setIzq(NodoArbol izq)
    {
        this.izq = izq;
    }

    public void setDer(NodoArbol n)
    {
        this.der = n;
    }

    public NodoArbol getDer()
    {
        return this.der;
    }

    /**
     * @return the et
     */
    public String getEt()
    {
        return et;
    }

    /**
     * @param et the et to set
     */
    public void setEt(String et)
    {
        this.et = et;
    }

    /**
     * @return the arr
     */
    public Object getObj()
    {
        return obj;
    }

    /**
     * @param obj the arr to set
     */
    public void setArr(Object obj)
    {
        this.obj = obj;
    }
}
