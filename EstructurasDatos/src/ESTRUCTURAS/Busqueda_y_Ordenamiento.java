/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class Busqueda_y_Ordenamiento
{

    public static int[] quickSort(int[] arr)
    {
        int indicePibote=arr.length/2;
        for (int i = indicePibote; i > 0; i=i/2)
        {
            for (int j = 0; i < indicePibote - 1; i++)
            {
                if (arr[j] > arr[j + 1])
                {
                    int aux = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = aux;
                }
                if (j > 0)
                {
                    if (arr[j] < arr[j - 1])
                    {
                        int aux = arr[j - 1];
                        arr[j - 1] = arr[j];
                        arr[j] = aux;
                    }
                }
            }
            for (int j = indicePibote + 1; i < arr.length - 1; i++)
            {
                if (arr[j] > arr[j + 1])
                {
                    int aux = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = aux;
                }
                if (j > 0)
                {
                    if (arr[j] < arr[j - 1])
                    {
                        int aux = arr[j - 1];
                        arr[j - 1] = arr[j];
                        arr[j] = aux;
                    }
                }
            }
        }
        return arr;
    }

    public static int[] bubleSort(int[] arr)
    {
        for (int i = 0; i < arr.length - 1; i++)
        {
            for (int j = 0; j < arr.length -i- 1; j++)
            {
                if (arr[j] > arr[j + 1])
                {
                    int aux = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = aux;
                }
                if (j > 0)
                {
                    if (arr[j] < arr[j - 1])
                    {
                        int aux = arr[j - 1];
                        arr[j - 1] = arr[j];
                        arr[j] = aux;
                    }
                }
            }
        }
        return arr;
    }
    public static String[] bubleSort(String[] arr)
    {
        for (int i = 0; i < arr.length - 1; i++)
        {
            for (int j = 0; j < arr.length -i- 1; j++)
            {
                if (arr[j].compareTo(arr[j + 1])>0)
                {
                    String aux = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = aux;
                }
                if (j > 0)
                {
                    if (arr[j].compareTo(arr[j - 1])<0)
                    {
                        String aux = arr[j - 1];
                        arr[j - 1] = arr[j];
                        arr[j] = aux;
                    }
                }
            }
        }
        return arr;
    }
    public static Double[] bubleSort(Double[] arr)
    {
        for (int i = 0; i < arr.length - 1; i++)
        {
            for (int j = 0; j < arr.length -i- 1; j++)
            {
                if (arr[j] > arr[j + 1])
                {
                    Double aux = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = aux;
                }
                if (j > 0)
                {
                    if (arr[j] < arr[j - 1])
                    {
                        Double aux = arr[j - 1];
                        arr[j - 1] = arr[j];
                        arr[j] = aux;
                    }
                }
            }
        }
        return arr;
    }
}
