package ESTRUCTURAS;

/**
 *
 * @author alefdelgado
 */
public class Services implements java.io.Serializable
{

    String nom;
    double precio;
    int capacidad;

    public Services()
    {
    }

    public Services(String nom, double precio, int capacidad)
    {
        this.nom = nom;
        this.precio = precio;
        this.capacidad = capacidad;
    }

    public String getNom()
    {
        return nom;
    }

    public void setNom(String nom)
    {
        this.nom = nom;
    }

    public double getPrecio()
    {
        return precio;
    }

    public void setPrecio(double precio)
    {
        this.precio = precio;
    }

    public int getCapacidad()
    {
        return capacidad;
    }

    public void setCapacidad(int capacidad)
    {
        this.capacidad = capacidad;
    }

    public boolean lleno(Nodo2 nodoAuto)
    {
        int cuenta=0;
        if (nodoAuto != null)
        {
            Nodo2 aux = nodoAuto;
            do
            {
                cuenta++;
                aux = aux.getSig();
            } while (aux != nodoAuto);
            if (cuenta >= capacidad)
            {
                System.out.println("Servicio lleno");
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString()
    {
        return nom;
    }

}
