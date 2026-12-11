/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class Lista implements java.io.Serializable
{
   private Nodo2 root;
   
   public void inserta(Nodo2 n)
    {
        if (n == null)
        {
            if (getRoot().getSig()==null&&getRoot().getAfter()==null)
            {
                getRoot().setSig(getRoot());
                getRoot().setAfter(getRoot());
            }
            System.out.println("no se puede insertar");
            return;
        }
        if (getRoot() == null)
        {
            setRoot(n);
            getRoot().setSig(n);
            getRoot().setAfter(n);
            return;
        }
        // Comparación alfabética: getRoot().et < n.et
        if (getRoot().getEt().compareTo(n.getEt()) < 0)
        {
            if (getRoot().getSig()==null&&getRoot().getAfter()==null)
            {
                getRoot().setSig(getRoot());
                getRoot().setAfter(getRoot());
            }
            n.setSig(getRoot().getSig());
            getRoot().setSig(n);
            n.setAfter(getRoot());
            setRoot(n);
            getRoot().getSig().setAfter(getRoot());
            return ;
        }
        // Comparación alfabética: getRoot().getSig().et > n.et
        if (getRoot().getSig().getEt().compareTo(n.getEt()) > 0)
        {
            n.setSig(getRoot().getSig());
            n.setAfter(getRoot());
            getRoot().getSig().setAfter(n);
            getRoot().setSig(n);
        }
        Nodo2 aux = getRoot().getSig();
        // Comparación alfabética: n.et > aux.et
        while (n.getEt().compareTo(aux.getEt()) > 0)
        {
            // Comparación alfabética: n.et < aux.getSig().et
            if (n.getEt().compareTo(aux.getSig().getEt()) < 0)
            {
                n.setSig(aux.getSig());
                n.setAfter(aux);
                aux.getSig().setAfter(n);
                aux.setSig(n);
                return ;
            }
            aux = aux.getSig();
        }
        // Comparación alfabética: n.et < aux.et
        if (n.getEt().compareTo(aux.getEt()) < 0)
        {
            aux=getRoot();
            setRoot(n);
            getRoot().setSig(aux);
        }
    }
    
   public Nodo2 elimina(String n)
   {
       return null;
   }
   
   public Nodo2 getRoot()
    {
        return root;
    }
    
   public String desp()
    {
        String s = "";
        Nodo2 aux = getRoot().getSig();
        while (aux != getRoot())
        {
            s += aux.getEt() + "\n";
            aux = aux.getSig();
        }
        s += aux.getEt() + "\n";
        return s;
    }

    /**
     * @param root the root to set
     */
    public void setRoot(Nodo2 root)
    {
        this.root = root;
        System.out.println("root ");
        
    }
   
}