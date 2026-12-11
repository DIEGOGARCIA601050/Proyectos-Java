/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class ListaDoblementeE
{
    private Nodo2 root;
    
    public void inserta(Nodo2 n)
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
        
        Nodo2 aux = getRoot();
        
        // Comparación alfabética: n.et > aux.et
        while (n.getEt().compareTo(aux.getEt()) > 0)
        {
            if (aux.getSig() == null)
            {
                aux.setSig(n);
                n.setAfter(aux);
                return;
            }
            // Comparación alfabética: n.et < aux.getSig().et
            if (n.getEt().compareTo(aux.getSig().getEt()) < 0)
            {
                n.setSig(aux.getSig());
                aux.getSig().setAfter(n);
                n.setAfter(aux);
                aux.setSig(n);
                return;
            }

            aux = aux.getSig();
        }
        
        // Comparación alfabética: n.et < aux.et
        if (n.getEt().compareTo(aux.getEt()) < 0)
        {
            aux = root;
            root = n;
            root.setSig(aux);
            aux.setAfter(root);
        }
    }

    public Nodo2 getRoot()
    {
        return root;
    }

    public void setRoot(Nodo2 root)
    {
        this.root = root;
    }
    
    public String desp()
    {
        String s = "";
        Nodo2 aux = root;
        while (aux != null)
        {
            s += aux.getEt() + "\n";
            aux = aux.getSig();
        }
        return s;
    }
}