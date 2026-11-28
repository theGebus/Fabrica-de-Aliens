
package fabricaAliensJunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import fabricaAliens.Aliens;

public class PruebaFinalAliens {

    private static final double TOLERANCIA = 0.0001;

    // =========================================
    // 1. CONSTRUCTOR Y GETTERS
    // =========================================

    @Test
    public void probarConstructorYTodosLosGetters() {

        Aliens alien = new Aliens(15, "Verde");

        assertEquals(15, alien.getTamanio());
        assertEquals("Verde", alien.getColor());

        assertEquals(0, alien.getNumeroDeOjos());
        assertEquals(0, alien.getNumeroDeBrazos());
        assertEquals(0, alien.getNumeroDePies());

        assertEquals(0.75, alien.getPrecioDeOjos(), TOLERANCIA);
        assertEquals(3.00, alien.getPrecioDelCuerpo(), TOLERANCIA);
        assertEquals(1.50, alien.getPrecioDeExtremidad(), TOLERANCIA);
        assertEquals(0.00, alien.precioTotal, TOLERANCIA);
    }



    @Test
    public void probarTamanioMayorAlMaximo() {

        Aliens alien = new Aliens(40, "Rojo");

        assertEquals(30, alien.getTamanio());
        assertEquals(6.00, alien.getPrecioDelCuerpo(), TOLERANCIA);
        assertEquals(3.00, alien.getPrecioDeExtremidad(), TOLERANCIA);
        assertEquals(1.50, alien.getPrecioDeOjos(), TOLERANCIA);
    }




    // =========================================
    // 4. AGREGAR BRAZOS
    // =========================================

    @Test
    public void probarAgregarBrazos() {

        Aliens alien = new Aliens(15, "Verde");

        assertTrue(alien.agregarBrazos(2));
        assertEquals(2, alien.getNumeroDeBrazos());

        assertTrue(alien.agregarBrazos(3));
        assertEquals(5, alien.getNumeroDeBrazos());

        assertEquals(10.50, alien.precioTotal, TOLERANCIA);
    }

    // =========================================
    // 5. AGREGAR PIERNAS
    // =========================================

    @Test
    public void probarAgregarPiernas() {

        Aliens alien = new Aliens(15, "Verde");

        assertTrue(alien.agregarPiernas(2));
        assertEquals(2, alien.getNumeroDePies());

        assertTrue(alien.agregarPiernas(3));
        assertEquals(5, alien.getNumeroDePies());

        assertEquals(10.50, alien.precioTotal, TOLERANCIA);
    }



    // =========================================
    // 6. LIMITE DE EXTREMIDADES
    // =========================================

    @Test
    public void probarAceptarDiezExtremidades() {

        Aliens alien = new Aliens(15, "Verde");

        assertTrue(alien.agregarBrazos(6));
        assertTrue(alien.agregarPiernas(4));

        assertEquals(6, alien.getNumeroDeBrazos());
        assertEquals(4, alien.getNumeroDePies());

        assertEquals(18.00, alien.precioTotal, TOLERANCIA);
    }

    @Test
    public void probarRechazarMasDeDiezExtremidades() {

        Aliens alien = new Aliens(15, "Verde");

        alien.agregarBrazos(6);

        double precioAnterior = alien.precioTotal;

        assertFalse(alien.agregarPiernas(5));

        assertEquals(6, alien.getNumeroDeBrazos());
        assertEquals(0, alien.getNumeroDePies());

        assertEquals(precioAnterior, alien.precioTotal, TOLERANCIA);
    }

    @Test
    public void probarExtremidadesEnOrdenInverso() {

        Aliens alien = new Aliens(15, "Verde");

        assertTrue(alien.agregarPiernas(7));
        assertTrue(alien.agregarBrazos(3));

        assertEquals(7, alien.getNumeroDePies());
        assertEquals(3, alien.getNumeroDeBrazos());

        assertFalse(alien.agregarBrazos(1));

        assertEquals(7, alien.getNumeroDePies());
        assertEquals(3, alien.getNumeroDeBrazos());
    }

    // =========================================
    // 7. AGREGAR OJOS SEGUN EL TAMAÑO
    // =========================================

    @Test
    public void probarOjosAlienPequeno() {

        Aliens alien = new Aliens(5, "Verde");

        assertTrue(alien.agregarOjos(3));
        assertEquals(3, alien.getNumeroDeOjos());

        assertEquals(1.75, alien.precioTotal, TOLERANCIA);
    }



    @Test
    public void probarOjosAlienGrande() {

        Aliens alien = new Aliens(25, "Rojo");

        assertTrue(alien.agregarOjos(7));
        assertEquals(7, alien.getNumeroDeOjos());

        assertEquals(13.75, alien.precioTotal, TOLERANCIA);
    }


 

   

    @Test
    public void probarPrecioTotalDespuesDeCadaOperacion() {

        Aliens alien = new Aliens(15, "Verde");

        // Cuerpo: 3.00
        assertEquals(0.00, alien.getNumeroDeBrazos());
        assertEquals(3.00, alien.getPrecioDelCuerpo(), TOLERANCIA);

        // Agregar 2 brazos: 3.00 + 3.00
        assertTrue(alien.agregarBrazos(2));
        assertEquals(6.00, alien.precioTotal, TOLERANCIA);

        // Agregar 2 piernas: 6.00 + 3.00
        assertTrue(alien.agregarPiernas(2));
        assertEquals(9.00, alien.precioTotal, TOLERANCIA);

        // Agregar 3 ojos: 9.00 + 2.25
        assertTrue(alien.agregarOjos(3));
        assertEquals(11.25, alien.precioTotal, TOLERANCIA);
    }

 

    // =========================================
    // 10. PRUEBA COMPLETA DEL SISTEMA
    // =========================================

    @Test
    public void probarSistemaCompleto() {

        Aliens alien = new Aliens(15, "Verde");

        // Verificar datos iniciales
        assertEquals(15, alien.getTamanio());
        assertEquals("Verde", alien.getColor());

        // Agregar extremidades
        assertTrue(alien.agregarBrazos(3));
        assertTrue(alien.agregarPiernas(4));

        // Agregar ojos
        assertTrue(alien.agregarOjos(5));

        // Comprobar cantidades
        assertEquals(3, alien.getNumeroDeBrazos());
        assertEquals(4, alien.getNumeroDePies());
        assertEquals(5, alien.getNumeroDeOjos());

        // Precio:
        // Cuerpo = 3.00
        // Extremidades = 7 x 1.50 = 10.50
        // Ojos = 5 x 0.75 = 3.75
        // Total = 17.25

        assertEquals(17.25, alien.precioTotal, TOLERANCIA);
    }

    // =========================================
    // 11. METODO IMPRIMIR
    // =========================================

    @Test
    public void probarMetodoImprimir() {

        Aliens alien = new Aliens(15, "Verde");

        alien.agregarBrazos(2);
        alien.agregarPiernas(2);
        alien.agregarOjos(3);

        assertDoesNotThrow(() -> alien.imprimir());
    }

}
