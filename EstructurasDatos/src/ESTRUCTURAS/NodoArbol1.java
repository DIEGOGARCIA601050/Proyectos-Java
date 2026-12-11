package ESTRUCTURAS;

public class NodoArbol1
{

    private String et;
    private Object obj;
    int edad;
    private Nodo2 arr;
    NodoArbol1 next;
    NodoArbol1 after;

    public NodoArbol1(int edad)
    {
        this.edad = edad;
    }

    public NodoArbol1 getAfter()
    {
        return after;
    }

    public void setAfter(NodoArbol1 after)
    {
        this.after = after;
    }

    public void setSig(NodoArbol1 n)
    {
        this.next = n;
    }

    public NodoArbol1 getSig()
    {
        return this.next;
    }

    @Override
    public String toString()
    {
        return "Nodo1{" + "edad=" + edad + '}';
    }

    /**
     * @return the arr
     */
    public Nodo2 getArr()
    {
        return arr;
    }

    /**
     * @param arr the arr to set
     */
    public void setArr(Nodo2 arr)
    {
        this.arr = arr;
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
     * @return the obj
     */
    public Object getObj()
    {
        return obj;
    }

    /**
     * @param obj the obj to set
     */
    public void setObj(Object obj)
    {
        this.obj = obj;
    }
    
}
