/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 *
 * @author garcd
 */
public class TreeHash<K, V> implements java.util.Map<K, V>, java.io.Serializable
{

    Arbol arr[] = new Arbol[26];
    int size = 0;
    Set<Map.Entry<K, V>> entrySet = new HashSet();

    public int getHash(char c)
    {
        return Character.toUpperCase(c) - 'A';
    }

    public Arbol put(NodoArbol n)
    {
        if (n == null || n.getEt() == null)
        {
            System.out.println("No se puede insertar un nulo");
            return null;
        }
        int posicion = getHash(n.getEt().charAt(0));
        if (posicion >= 0 && posicion < 26)
        {
            if (arr[posicion] == null)
            {
                arr[posicion] = new Arbol();
            }
            EntradaHash<K, V> nuevaEntrada = new EntradaHash<>((K) n.getEt(), (V) n.getObj());
            if (entrySet.contains(nuevaEntrada))
            {
                arr[posicion].elimina(new NodoArbol[2], n.getEt(), n);
                arr[posicion].inserta(n);
                entrySet.remove(nuevaEntrada);
                entrySet.add(nuevaEntrada);
            } else
            {
                arr[posicion].inserta(n);
                entrySet.add(nuevaEntrada);
                size++; // Solo sumamos si es un elemento totalmente nuevo
            }
            return arr[posicion];
        } else
        {
            System.out.println("caracter " + n.getEt().charAt(0) + " y posición no válida, el primer caracter de la etiqueta debe ser una letra A-Z");
            return null;
        }
    }

    public NodoArbol get(String placa)
    {
        int posicion = getHash(placa.charAt(0));
        if (posicion >= 0 && posicion < 26)
        {
            return arr[posicion].busca(placa, arr[posicion].getR());
        }
        return null;
    }

    @Override
    public int size()
    {
        return size;
    }

    @Override
    public boolean isEmpty()
    {
        return size == 0;
    }

    @Override
    public boolean containsKey(Object key)
    {
        int posicion = getHash(key.toString().charAt(0));
        return arr[posicion] != null;
    }

    @Override
    public boolean containsValue(Object value)
    {
        return containsValue(value.toString());
    }

    public boolean containsValue(String placa)
    {
        int posicion = getHash(placa.charAt(0));
        if (posicion >= 0 && posicion < 26)
        {
            if (arr[posicion] != null)
            {
                Arbol arbolSeleccionado = arr[posicion];
                NodoArbol placaEncontrada = arbolSeleccionado.busca(placa, arbolSeleccionado.getR());
                if (placaEncontrada.getEt().equals(placa))
                {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public V get(Object key)
    {
        return (V) get(key.toString()).getObj();
    }

    @Override
    public V put(Object key, Object value)
    {
        NodoArbol n = new NodoArbol(key.toString(), value);
        return (V) put(n);
    }

    @Override
    public V remove(Object key)
    {
        int posicion = getHash(key.toString().charAt(0));
        if (posicion >= 0 && posicion < 26)
        {
            Arbol eliminado = arr[posicion];
            if (eliminado != null)
            {
                NodoArbol encontrado = eliminado.busca(key.toString(), eliminado.getR());
                if (encontrado != null)
                {
                    eliminado.elimina(new NodoArbol[2], encontrado.getEt(), encontrado);
                    entrySet.remove(new EntradaHash<>(encontrado.getEt(), encontrado.getObj()));
                    size--;
                    return (V) encontrado;
                }
            }
        }
        return null;
    }

    @Override
    public void putAll(Map m)
    {
        Object[] keySet = m.keySet().toArray();
        ArrayList values = new ArrayList(m.values());
        for (int i = 0; i < values.size(); i++)
        {
            put(keySet[i], values.get(i));
        }
    }

    @Override
    public void clear()
    {
        arr = new Arbol[26];
        entrySet.clear();
        size = 0;
    }

    @Override
    public Set keySet()
    {
        Set set = new HashSet();
        for (Entry<K, V> n : entrySet)
        {
            set.add(n.getKey());
        }
        return set;
    }

    @Override
    public Collection values()
    {
        List<V> listaValores = new ArrayList<>();
        for (Map.Entry<K, V> entry : entrySet)
        {
            listaValores.add(entry.getValue());
        }
        return listaValores;
    }

    @Override
    public Set entrySet()
    {
        return entrySet;
    }

    public Arbol elMasGrande()
    {
        int maximo = 0;
        for (int i = 0; i < arr.length; i++)
        {
            Arbol arbol = arr[i];
            if (arbol != null && arr[maximo] != null)
            {
                int cuentaActual = arbol.cuenta(arbol.getR());
                if (cuentaActual > arr[maximo].cuenta(arr[maximo].getR()))
                {
                    maximo = i;
                }
            }
        }
        return arr[maximo];
    }

    public static class EntradaHash<K, V> implements Map.Entry<K, V>
    {

        private final K key;
        private V value;

        public EntradaHash(K key, V value)
        {
            this.key = key;
            this.value = value;
        }

        @Override
        public K getKey()
        {
            return key;
        }

        @Override
        public V getValue()
        {
            return value;
        }

        @Override
        public V setValue(V value)
        {
            V old = this.value;
            this.value = value;
            return old;
        }

        @Override
        public int hashCode()
        {
            return Objects.hashCode(this.key);
        }

        @Override
        public boolean equals(Object obj)
        {
            if (this == obj)
            {
                return true;
            }
            if (obj == null)
            {
                return false;
            }
            if (getClass() != obj.getClass())
            {
                return false;
            }
            final EntradaHash<K, V> other = (EntradaHash<K, V>) obj;
            return this.key.toString().equals(other.key.toString());
        }
    }
}
