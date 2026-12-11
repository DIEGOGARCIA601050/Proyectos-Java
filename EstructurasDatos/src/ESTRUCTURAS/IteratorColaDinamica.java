/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class IteratorColaDinamica <T> implements java.util.Iterator
{
    ColaDinamica aux;

    public IteratorColaDinamica(ColaDinamica aux) {
        this.aux=aux;
    }
    
    @Override
    public boolean hasNext() {
        if (aux.frente!=null) {
            return true;
        }
        return false;
    }

    @Override
    public T next() {
        T seleccionado = (T) aux.elimina();
        return seleccionado;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
