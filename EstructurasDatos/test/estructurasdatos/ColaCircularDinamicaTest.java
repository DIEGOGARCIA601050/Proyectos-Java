/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package estructurasdatos;

import ESTRUCTURAS.Nodo;
import ESTRUCTURAS.ColaCircularDinamica;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author garcd
 */
public class ColaCircularDinamicaTest
{
    
    public ColaCircularDinamicaTest()
    {
    }
    
    @BeforeAll
    public static void setUpClass()
    {
    }
    
    @AfterAll
    public static void tearDownClass()
    {
    }
    
    @BeforeEach
    public void setUp()
    {
    }
    
    @AfterEach
    public void tearDown()
    {
    }

    /**
     * Test of inserta method, of class ColaCircularDinamica.
     */
    @Test
    public void testInserta()
    {
        System.out.println("inserta");
        Nodo n = null;
        ColaCircularDinamica instance = new ColaCircularDinamica();
        instance.inserta(n);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of elimina method, of class ColaCircularDinamica.
     */
    @Test
    public void testElimina()
    {
        System.out.println("elimina");
        ColaCircularDinamica instance = new ColaCircularDinamica();
        Nodo expResult = null;
        Nodo result = instance.elimina();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
