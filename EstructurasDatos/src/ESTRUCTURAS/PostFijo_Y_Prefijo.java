/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class PostFijo_Y_Prefijo
{
    public static String selector(String cadena)
    {
        String arr[]=new String[cadena.length()];
        PilasE<String> p=new PilasE<>(arr);
        String resultado="";
        
        for (int i = 0; i < cadena.length(); i++)
        {
            switch (cadena.charAt(i))
            {
                case '(':
                case '+':
                case '-':
                case '*':
                case '/':
                    p.inserta(""+cadena.charAt(i));
                    break;
                case ')':
                    resultado+=p.elimina();
                    break;
                default:
                    resultado+=cadena.charAt(i);
                    break;
            }
            
        }
        return resultado;
    }
    public static String prefijo(String cadena)
    {
        return selector(cadena)+cadena;
    }
    public static String postfijo(String cadena)
    {
        return cadena+selector(cadena);
    }
}
