/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class ListaSimplementeE
{

    private Nodo1 root;

    /**
     * @return the root
     */
    public Nodo1 getRoot()
    {
        return root;
    }

    /**
     * @param root the root to set
     */
    public void setRoot(Nodo1 root)
    {
        this.root = root;
    }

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
            return;
        }
        Nodo1 aux = getRoot();
        while (n.edad > aux.edad)
        {
            if (aux.getSig() == null)
            {
                aux.setSig(n);
                return;
            }
            if (n.edad < aux.getSig().edad)
            {
                n.setSig(aux.getSig());
                aux.setSig(n);
                return;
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

    public Nodo1 elimina(Nodo1 n)
    {
        if (n == null)
        {
            System.out.println("no se puede eliminar");
            return null;
        }
        if (getRoot() == null)
        {
            return null;
        }
        if (root.edad==n.edad)
        {
            root=root.getSig();
            return n;
        }
        Nodo1 aux = root;
        while (aux != null)
        {
            if (aux.getSig().edad==n.edad)
            {
                aux.setSig(aux.getSig().getSig());
                return n;
            }
            aux = aux.getSig();
        }
        return null;
    }

    public String desp()
    {
        String s = "";
        Nodo1 aux = root;
        while (aux != null)
        {
            s += aux.edad + "\n";
            aux = aux.getSig();
        }
        return s;
    }
}
