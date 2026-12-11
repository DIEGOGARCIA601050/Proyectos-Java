/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class Nodo2 implements java.io.Serializable
{
    private Object obj;
    private String et;
    private Nodo2 arr;
    private Nodo2 abj;
    Nodo2 next;
    Nodo2 after;

    public Nodo2(String et,Object obj)
    {
        this.et = et;
        this.obj=obj;
        System.out.println("");
    }

    public Nodo2 getAfter()
    {
        return after;
    }

    public void setAfter(Nodo2 after)
    {
        this.after = after;
    }
    
    
    
    public void setSig(Nodo2 n)
    {
        this.next=n;
    }
    public Nodo2 getSig()
    {
        return this.next;
    }

    @Override
    public String toString()
    {
        return "Nodo1{" + "et=" + getEt() + '}';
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
    public void setEt(String etiqueta)
    {
        this.et=etiqueta;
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

    /**
     * @return the abj
     */
    public Nodo2 getAbj()
    {
        return abj;
    }

    /**
     * @param abj the abj to set
     */
    public void setAbj(Nodo2 abj)
    {
        this.abj = abj;
    }
    
}
