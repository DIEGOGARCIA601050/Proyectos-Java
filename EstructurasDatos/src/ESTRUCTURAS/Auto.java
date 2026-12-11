/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author dvdib
 */
public class Auto implements Serializable
{
    private String placas;
    private String modelo;
    private int anio;
    private Date fechaIngreso;

    public Auto()
    {
    }

    public Auto(String placas, String modelo, int anio, Date fechaIngreso)
    {
        this.placas = placas;
        this.modelo = modelo;
        this.anio = anio;
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * @return the placas
     */
    public String getPlacas()
    {
        return placas;
    }

    /**
     * @param placas the placas to set
     */
    public void setPlacas(String placas)
    {
        this.placas = placas;
    }

    /**
     * @return the modelo
     */
    public String getModelo()
    {
        return modelo;
    }

    /**
     * @param modelo the modelo to set
     */
    public void setModelo(String modelo)
    {
        this.modelo = modelo;
    }

    /**
     * @return the anio
     */
    public int getAnio()
    {
        return anio;
    }

    /**
     * @param anio the anio to set
     */
    public void setAnio(int anio)
    {
        this.anio = anio;
    }

    /**
     * @return the fechaIngreso
     */
    public Date getFechaIngreso()
    {
        return fechaIngreso;
    }

    /**
     * @param fechaIngreso the fechaIngreso to set
     */
    public void setFechaIngreso(Date fechaIngreso)
    {
        this.fechaIngreso = fechaIngreso;
    }
    
    public String desp()
    {
        return placas;
    }

    @Override
    public String toString()
    {
        return placas;
    }
    
}
