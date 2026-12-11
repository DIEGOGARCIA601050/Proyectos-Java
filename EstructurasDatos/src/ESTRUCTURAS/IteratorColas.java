/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class IteratorColas <T> implements java.util.Iterator
{
    int contador=-1;
    Colas aux;

    public IteratorColas(Colas aux) {
        this.aux=aux;
    }
    
    @Override
    public boolean hasNext() {
        if (contador<aux.length()) {
            return true;
        }
        return false;
    }

    @Override
    public T next() {
        T seleccionado = (T) aux.elimina();
        aux.inserta(seleccionado);
        contador++;
        return seleccionado;
    }

    @Override
    public void remove() {
        aux.elimina();
    }

}
