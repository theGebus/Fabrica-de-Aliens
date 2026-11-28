
package fabricaAliensJunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fabricaAliens.Aliens;

public class PruebaPrecioJunit {

    @Test
    public void testAsignacionAtributos() {

        Aliens muñeco1 = new Aliens(25, "Amarillo");

        assertEquals(25, muñeco1.getTamanio());
        assertEquals("Amarillo", muñeco1.getColor());
    }

    @Test
    public void testTamanioMinimo() {

        Aliens muñeco1 = new Aliens(3, "Verde");

        assertEquals(5, muñeco1.getTamanio());
    }

    @Test
    public void testTamanioMaximo() {

        Aliens muñeco1 = new Aliens(40, "Azul");

        assertEquals(30, muñeco1.getTamanio());
    }

    @Test
    public void testTamanioDentroDelRango() {

        Aliens muñeco1 = new Aliens(15, "Rojo");

        assertEquals(15, muñeco1.getTamanio());
    }

    @Test
    public void testPrecioDelCuerpo() {

        Aliens muñeco1 = new Aliens(25, "Amarillo");

        assertEquals(5.0, muñeco1.getPrecioDelCuerpo(), 0.001);
    }

    @Test
    public void testPrecioDeExtremidad() {

        Aliens muñeco1 = new Aliens(25, "Amarillo");

        assertEquals(2.5, muñeco1.getPrecioDeExtremidad(), 0.001);
    }

    @Test
    public void testPrecioDeOjos() {

        Aliens muñeco1 = new Aliens(25, "Amarillo");

        assertEquals(1.25, muñeco1.getPrecioDeOjos(), 0.001);
    }

    @Test
    public void testPreciosConTamanioAjustado() {

        Aliens muñeco1 = new Aliens(40, "Azul");

        assertEquals(30, muñeco1.getTamanio());
        assertEquals(6.0, muñeco1.getPrecioDelCuerpo(), 0.001);
        assertEquals(3.0, muñeco1.getPrecioDeExtremidad(), 0.001);
        assertEquals(1.5, muñeco1.getPrecioDeOjos(), 0.001);
    }

}
