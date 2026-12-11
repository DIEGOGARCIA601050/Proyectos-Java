/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class Nodo <T> implements java.io.Serializable
{
    private Nodo arr;
    private T obj;
    private Nodo next;
    private Nodo after;
    private String et;
    private Nodo abj;

    public Nodo(T obj, String et)
    {
        this.obj = obj;
        this.et=et;
    }
    public void setSig(Nodo n)
    {
        this.setNext(n);
    }
    public Nodo getSig()
    {
        return this.getNext();
    }

    /**
     * @return the obj
     */
    public T getObj()
    {
        return obj;
    }

    /**
     * @param obj the obj to set
     */
    public void setObj(T obj)
    {
        this.obj = obj;
    }

    /**
     * @return the next
     */
    public Nodo getNext()
    {
        return next;
    }

    /**
     * @param next the next to set
     */
    public void setNext(Nodo next)
    {
        this.next = next;
    }

    /**
     * @return the after
     */
    public Nodo getAnt()
    {
        return after;
    }

    /**
     * @param after the after to set
     */
    public void setAnt(Nodo after)
    {
        this.after = after;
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
     * @return the abj
     */
    public Nodo getAbj()
    {
        return abj;
    }

    /**
     * @param abj the abj to set
     */
    public void setAbj(Nodo abj)
    {
        this.abj = abj;
    }

    /**
     * @return the arr
     */
    public Nodo getArr()
    {
        return arr;
    }

    /**
     * @param arr the arr to set
     */
    public void setArr(Nodo arr)
    {
        this.arr = arr;
    }
    
}
