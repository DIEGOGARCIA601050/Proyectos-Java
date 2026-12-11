/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ESTRUCTURAS;

/**
 *
 * @author garcd
 */
public class ValidarCaracteresDeApertura
{
    TablaHash<Character,Character> tablaCaracteres=new TablaHash<>(3);

    public ValidarCaracteresDeApertura()
    {
        tablaCaracteres.put(')', '(');
        tablaCaracteres.put(']', '[');
        tablaCaracteres.put('}', '{');
    }
    
    public static boolean compararCaracter(char caracterCierre, PilasE<Character> pila)
    {
        if (!pila.vacia()&&pila.conseguir() == caracterCierre)
        {
            pila.elimina();
            return true;
        }
        return false;
    }
    
    public boolean validarCadena(String txt)
    {
        boolean esValido = false;
        PilasE<Character> caracteres = new PilasE<Character>(new Character[txt.length()]);
        for (int i = 0; i < txt.length(); i++)
        {
            char c = txt.charAt(i);

            if (c == '(' || c == '{' || c == '[')
            {
                caracteres.inserta(c);
            } else
            {
                esValido = compararCaracter(tablaCaracteres.get(c), caracteres);
                if(!esValido)
                {
                    return false;
                }
            }
        }
        return caracteres.vacia();
    }
}
