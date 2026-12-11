/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

import java.util.ArrayList;

/**
 *
 * @author garcd
 */
public class Grafo
{

    int arr[][];
    ArrayList<Integer> rc = new ArrayList<>();
    ArrayList<ArrayList<Integer>> caminos = new ArrayList<ArrayList<Integer>>();
    int cam = 0, ncam = 0, pos = -1, menor = -1;

    public Grafo(int[][] arr)
    {
        caminos.add(rc);
        this.arr = arr;
    }

    public void recorrer()
    {
        for (int i = 0; i < arr.length - 1; i++)
        {
            caminoMasCorto(arr[i]);
        }
    }

    public void caminoMasCorto(int[] arr1)
    {
        int anteriorCam = 0;
        for (int i = 0; i < arr1.length; i++)
        {
            if (arr1 == arr[0])
            {
                cam = 0;
            }
            if (i == arr.length - 1 && arr1 == arr[arr.length - 2])
            {
                rc.add(cam + arr1[i]);

                return;
            }
            if (arr1[i] != 0)
            {
                anteriorCam = cam;
                cam += arr1[i];
                caminoMasCorto(arr[i]);
                cam = anteriorCam;
            }
        }
        if (arr1 == arr[0])
        {
            rc.sort(java.util.Comparator.naturalOrder());
            System.out.println("el camino mas corto es de longitud "+rc.getFirst());
        }
    }
}
