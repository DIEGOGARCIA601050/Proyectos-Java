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
import java.util.TreeSet;

/**
 *
 * @author garcd
 */
public class TablaHash <K, V> implements java.util.Map<K, V>
{
    int size=0;
    int i=-1;
    Set<Map.Entry<K, V>> entrySet = new HashSet();
    V arr[];
    K claves[];

    public TablaHash(V[] arr)
    {
        this.arr = arr;
        claves=(K[]) new Object[arr.length];
    }
    
    public TablaHash(int tamaño)
    {
        this.arr = (V[]) new Object[tamaño];
        claves=(K[]) new Object[arr.length];
    }
    
    
    
    public int getHash()
    {
        i++;
        if(i==arr.length)
        {
            i=0;
        }
        return i;
    }
    @Override
    public int size()
    {
        return size;
    }

    @Override
    public boolean isEmpty()
    {
        return size==0;
    }

    @Override
    public boolean containsKey(Object key)
    {
        return keySet().contains(key);
    }

    @Override
    public boolean containsValue(Object value)
    {
        return values().contains(value);
    }

    @Override
    public V get(Object key)
    {
        ArrayList<K> keys = new java.util.ArrayList<>(keySet());
        keys.removeIf(Objects::isNull);
        int posicion = keys.indexOf(key);
        V value = arr[posicion];
        return value;
    }

    @Override
    public V put(K key, V value)
    {
        if(key!=null&&value!=null)
        {
            int posicion=getHash();
            claves[posicion]=key;
            arr[posicion]=value;
            if (entrySet.contains(new EntradaHash<>(key,value)))
            {
                entrySet.remove(new EntradaHash<>(key,value));
                entrySet.add(new EntradaHash<>(key,value));
                return arr[posicion];
            }
            entrySet.add(new EntradaHash<>(key,value));
            size++;
            return arr[posicion];
        }
        return null;
    }

    @Override
    public V remove(Object key)
    {
        int posicionAeliminar = new java.util.ArrayList<>(keySet()).indexOf(key);
        V value = arr[posicionAeliminar];
        arr[posicionAeliminar]=null;
        entrySet.remove(new EntradaHash<>(claves[posicionAeliminar], value));
        claves[posicionAeliminar]=null;
        size--;
        return value;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m)
    {
        ArrayList<Object> keySet = new ArrayList(Arrays.asList(m.keySet().toArray()));
        keySet.removeIf(Objects::isNull);
        ArrayList values = new ArrayList(m.values());
        values.removeIf(Objects::isNull);
        for (int i = 0; i < keySet.size(); i++)
        {
            put((K) keySet.get(i), (V) values.get(i));
        }
    }

    @Override
    public void clear()
    {
        arr=(V[]) new Object[size];
        claves=(K[]) new Object[size];
        entrySet.clear();
        i=-1;
        size=0;
    }

    @Override
    public Set<K> keySet()
    {
        Set keySet=new HashSet();
        for(int i=0;i<size;i++)
        {
            keySet.add(claves[i]);
        }
        return keySet;
    }

    @Override
    public Collection<V> values()
    {
        List<V> values=new ArrayList<>();
        for(int i=0;i<size;i++)
        {
            values.add(arr[i]);
        }
        return values;
    }

    @Override
    public Set<Entry<K, V>> entrySet()
    {
        return entrySet;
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
