package com.ejemplo;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas unitarias para la clase Utilidades
 */
public class UtilidadesTest {
    
    private Utilidades utilidades;
    
    @Before
    public void setUp() {
        utilidades = new Utilidades();
    }
    
    @Test
    public void testSuma() {
        int resultado = utilidades.suma(5, 3);
        assertEquals(8, resultado);
    }
    
    @Test
    public void testResta() {
        int resultado = utilidades.resta(10, 4);
        assertEquals(6, resultado);
    }
}
