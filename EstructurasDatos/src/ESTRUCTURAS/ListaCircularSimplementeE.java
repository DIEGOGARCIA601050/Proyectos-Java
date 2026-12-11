/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class ListaCircularSimplementeE
{
   Nodo1 root;
   public void inserta(Nodo1 n)
    {
        if (n == null)
        {
            System.out.println("no se puede insertar");
            return;
        }
        if (getRoot() == null)
        {
            root = n;
            root.setSig(n);
            return;
        }
        if (root.edad<n.edad)
        {
            n.setSig(root.getSig());
            root.setSig(n);
            root=n;
        }
        if (root.getSig().edad>n.edad)
        {
            n.setSig(root.getSig());
            root.setSig(n);
        }
        Nodo1 aux = getRoot().getSig();
        while (n.edad > aux.edad)
        {
            if (n.edad<aux.getSig().edad)
            {
                n.setSig(aux.getSig());
                aux.setSig(n);
                return ;
            }
            aux = aux.getSig();
        }
        if (n.edad < aux.edad)
        {
            aux=root;
            root=n;
            root.setSig(aux);
        }
    }
   public Nodo1 getRoot()
    {
        return root;
    }
   public String desp()
    {
        String s = "";
        Nodo1 aux = root.getSig();
        while (aux != root)
        {
            s += aux.edad + "\n";
            aux = aux.getSig();
        }
        s += aux.edad + "\n";
        return s;
    }
}